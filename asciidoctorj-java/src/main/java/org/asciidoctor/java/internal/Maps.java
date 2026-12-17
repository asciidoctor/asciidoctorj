package org.asciidoctor.java.internal;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Internal: Creates mutable, ordered Maps that permit null values, in one expression.
 *
 * <p>This class is necessary because the JDK has no equivalent factory: {@link Map#of} rejects null values,
 * and a {@link LinkedHashMap} needs one statement for each entry. Asciidoctor supports null values for options
 * and attributes, and these have a different meaning than an absent one. For example, a null {@code subs}
 * option prevents the substitutions of a {@link org.asciidoctor.java.Block}, but with an absent one, the {@code subs} attribute
 * or the defaults of the block apply.
 *
 * <p>Use {@link #of} only when at least one of these conditions is true:
 * <ul>
 * <li>A value can be null. {@link Map#of} throws a {@link NullPointerException} for a null value.</li>
 * <li>The code that receives the Map changes it. A Map from {@link Map#of} is immutable.</li>
 * <li>The iteration order is important. {@link Map#of} does not keep the order of the entries.</li>
 * </ul>
 *
 * <p>In all other cases, use {@link Map#of}.
 */
public final class Maps {
    private Maps() {
    }

    /**
     * Creates a mutable, ordered Map from the specified key/value pairs. Unlike {@link Map#of}, null values are
     * permitted.
     *
     * @param keyValues alternating keys (Strings) and values
     * @return a new mutable Map
     */
    public static Map<String, Object> of(Object... keyValues) {
        if (keyValues.length % 2 != 0) {
            throw new IllegalArgumentException("expecting an even number of arguments");
        }
        Map<String, Object> map = new LinkedHashMap<>();
        for (int i = 0; i < keyValues.length; i += 2) {
            map.put((String) keyValues[i], keyValues[i + 1]);
        }
        return map;
    }
}
