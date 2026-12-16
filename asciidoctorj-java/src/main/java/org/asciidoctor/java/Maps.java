package org.asciidoctor.java;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Internal: Map operations that stand in for the Ruby Hash literals relied upon by the processor.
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
