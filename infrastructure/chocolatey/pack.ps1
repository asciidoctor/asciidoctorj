<#
.SYNOPSIS
  Creates a Chocolatey package of a released version of AsciidoctorJ.

.DESCRIPTION
  Downloads the distribution of the given version from Maven Central to compute its checksum,
  copies the packaging files to the output directory with the version and the checksum filled in,
  and runs "choco pack" there (unless -SkipPack is set).

  There is one package for each implementation: asciidoctorj-jruby (JRuby implementation) and
  asciidoctorj-java (Java implementation).
  The package asciidoctorj is deprecated, so it has no file and only depends on asciidoctorj-jruby.

  The Chocolatey Community Repository does not accept a dot in the pre-release label of a version,
  so the package of the version 4.0.0-alpha.1 gets the version 4.0.0-alpha1.

.EXAMPLE
  .\pack.ps1 -Version 4.0.0 -Package asciidoctorj-jruby

.EXAMPLE
  .\pack.ps1 -Version 4.0.0 -Package asciidoctorj-java
#>
param(
  [Parameter(Mandatory = $true)]
  [string] $Version,
  [Parameter(Mandatory = $true)]
  [ValidateSet('asciidoctorj-jruby', 'asciidoctorj-java', 'asciidoctorj')]
  [string] $Package,
  [string] $OutputDirectory = (Join-Path (Join-Path $PSScriptRoot 'build') $Package),
  [switch] $SkipPack
)

$ErrorActionPreference = 'Stop'

if ($Version -notmatch '^\d+\.\d+\.\d+(-[0-9A-Za-z.]+)?$') {
  throw "Invalid version: $Version (expected a version such as 4.0.0 or 4.0.0-alpha.1)"
}
if ([int] ($Version -split '\.')[0] -lt 4) {
  throw "The package of the version $Version must be created from the v3.1.x branch (the distribution is named asciidoctorj-jruby-cli since 4.0.0)"
}

# 4.0.0-alpha.1 -> 4.0.0-alpha1
$release, $preRelease = $Version -split '-', 2
$packageVersion = if ($preRelease) { "$release-$($preRelease.Replace('.', ''))" } else { $release }
Write-Host "Package version: $packageVersion"

# the Maven artifact that provides the distribution (zip) of the implementation
# the deprecated package asciidoctorj has none, since it only depends on asciidoctorj-jruby
# TODO(4.0.0): remove the package asciidoctorj (its directory, the value of ValidateSet and the condition on the artifact)
$artifact = @{ 'asciidoctorj-jruby' = 'asciidoctorj-jruby-cli'; 'asciidoctorj-java' = 'asciidoctorj-java-cli' }[$Package]
$sourceDirectory = Join-Path $PSScriptRoot $Package

$files = @("$Package.nuspec")
$checksum = ''
if ($artifact) {
  $files += 'tools/chocolateyinstall.ps1', 'tools/chocolateyuninstall.ps1'
  $url = "https://repo1.maven.org/maven2/org/asciidoctor/$artifact/$Version/$artifact-$Version-bin.zip"
  $distribution = Join-Path ([System.IO.Path]::GetTempPath()) "$artifact-$Version-bin.zip"
  Write-Host "Downloading $url"
  $ProgressPreference = 'SilentlyContinue'
  Invoke-WebRequest -Uri $url -OutFile $distribution -UseBasicParsing
  $checksum = (Get-FileHash -Path $distribution -Algorithm SHA256).Hash.ToLower()
  Remove-Item $distribution
  Write-Host "SHA-256: $checksum"
}

if (Test-Path $OutputDirectory) {
  Remove-Item $OutputDirectory -Recurse -Force
}
New-Item -ItemType Directory -Path $OutputDirectory | Out-Null
$utf8 = New-Object System.Text.UTF8Encoding $false
foreach ($file in $files) {
  $content = [System.IO.File]::ReadAllText((Join-Path $sourceDirectory $file))
  $content = $content.Replace('@PACKAGE_VERSION@', $packageVersion).Replace('@VERSION@', $Version).Replace('@CHECKSUM@', $checksum)
  $target = Join-Path $OutputDirectory $file
  New-Item -ItemType Directory -Path (Split-Path -Parent $target) -Force | Out-Null
  [System.IO.File]::WriteAllText($target, $content, $utf8)
}

if (-not $SkipPack) {
  choco pack (Join-Path $OutputDirectory "$Package.nuspec") --output-directory $OutputDirectory
  if ($LASTEXITCODE -ne 0) {
    throw "choco pack failed with exit code $LASTEXITCODE"
  }
}
