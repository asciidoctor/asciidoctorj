<#
.SYNOPSIS
  Creates the Chocolatey package of a released version of AsciidoctorJ.

.DESCRIPTION
  Downloads the distribution of the given version from Maven Central to compute its checksum,
  copies the packaging files to the output directory with the version and the checksum filled in,
  and runs "choco pack" there (unless -SkipPack is set).

  The Chocolatey Community Repository does not accept a dot in the pre-release label of a version,
  so the package of the version 4.0.0-alpha.1 gets the version 4.0.0-alpha1.

.EXAMPLE
  .\pack.ps1 -Version 4.0.0
#>
param(
  [Parameter(Mandatory = $true)]
  [string] $Version,
  [string] $OutputDirectory = (Join-Path $PSScriptRoot 'build'),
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

$url = "https://repo1.maven.org/maven2/org/asciidoctor/asciidoctorj-jruby-cli/$Version/asciidoctorj-jruby-cli-$Version-bin.zip"
$distribution = Join-Path ([System.IO.Path]::GetTempPath()) "asciidoctorj-jruby-cli-$Version-bin.zip"
Write-Host "Downloading $url"
$ProgressPreference = 'SilentlyContinue'
Invoke-WebRequest -Uri $url -OutFile $distribution -UseBasicParsing
$checksum = (Get-FileHash -Path $distribution -Algorithm SHA256).Hash.ToLower()
Remove-Item $distribution
Write-Host "SHA-256: $checksum"

if (Test-Path $OutputDirectory) {
  Remove-Item $OutputDirectory -Recurse -Force
}
New-Item -ItemType Directory -Path (Join-Path $OutputDirectory 'tools') | Out-Null
$utf8 = New-Object System.Text.UTF8Encoding $false
foreach ($file in 'asciidoctorj.nuspec', 'tools/chocolateyinstall.ps1', 'tools/chocolateyuninstall.ps1') {
  $content = [System.IO.File]::ReadAllText((Join-Path $PSScriptRoot $file))
  $content = $content.Replace('@PACKAGE_VERSION@', $packageVersion).Replace('@VERSION@', $Version).Replace('@CHECKSUM@', $checksum)
  [System.IO.File]::WriteAllText((Join-Path $OutputDirectory $file), $content, $utf8)
}

if (-not $SkipPack) {
  choco pack (Join-Path $OutputDirectory 'asciidoctorj.nuspec') --output-directory $OutputDirectory
  if ($LASTEXITCODE -ne 0) {
    throw "choco pack failed with exit code $LASTEXITCODE"
  }
}
