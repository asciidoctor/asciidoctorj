$ErrorActionPreference = 'Stop'

$adocjVersion = '@VERSION@'
$toolsDir     = Split-Path -Parent $MyInvocation.MyCommand.Definition

# both packages provide the asciidoctorj command
if (Test-Path (Join-Path $env:ChocolateyInstall 'lib\asciidoctorj-java')) {
  throw 'The package asciidoctorj-java (Java implementation) is installed and provides the asciidoctorj command. Uninstall it first: choco uninstall asciidoctorj-java'
}

$packageArgs = @{
  packageName   = $env:ChocolateyPackageName
  unzipLocation = $toolsDir
  url           = "https://repo1.maven.org/maven2/org/asciidoctor/asciidoctorj-jruby-cli/$adocjVersion/asciidoctorj-jruby-cli-$adocjVersion-bin.zip"
  checksum      = '@CHECKSUM@'
  checksumType  = 'sha256'
}

Install-ChocolateyZipPackage @packageArgs

Install-BinFile -Name 'asciidoctorj' -Path "$toolsDir\asciidoctorj-jruby-cli-$adocjVersion\bin\asciidoctorj.bat"
