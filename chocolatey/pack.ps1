<#
.SYNOPSIS
  Creates the Chocolatey package of a released version of AsciidoctorJ.

.DESCRIPTION
  Downloads the distribution of the given version from Maven Central to compute its checksum,
  copies the packaging files to the output directory with the version and the checksum filled in,
  and runs "choco pack" there (unless -SkipPack is set).

.EXAMPLE
  .\pack.ps1 -Version 3.1.0
#>
param(
  [Parameter(Mandatory = $true)]
  [string] $Version,
  [string] $OutputDirectory = (Join-Path $PSScriptRoot 'build'),
  [switch] $SkipPack
)

$ErrorActionPreference = 'Stop'

# the pre-releases are not published to Chocolatey
if ($Version -notmatch '^\d+\.\d+\.\d+$') {
  throw "Invalid version: $Version (expected a final version such as 3.1.0)"
}

$url = "https://repo1.maven.org/maven2/org/asciidoctor/asciidoctorj/$Version/asciidoctorj-$Version-bin.zip"
$distribution = Join-Path ([System.IO.Path]::GetTempPath()) "asciidoctorj-$Version-bin.zip"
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
  $content = $content.Replace('@VERSION@', $Version).Replace('@CHECKSUM@', $checksum)
  [System.IO.File]::WriteAllText((Join-Path $OutputDirectory $file), $content, $utf8)
}

if (-not $SkipPack) {
  choco pack (Join-Path $OutputDirectory 'asciidoctorj.nuspec') --output-directory $OutputDirectory
  if ($LASTEXITCODE -ne 0) {
    throw "choco pack failed with exit code $LASTEXITCODE"
  }
}
