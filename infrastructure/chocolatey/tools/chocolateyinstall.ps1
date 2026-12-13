$ErrorActionPreference = 'Stop'

$adocjVersion = '@VERSION@'
$toolsDir     = Split-Path -Parent $MyInvocation.MyCommand.Definition

$packageArgs = @{
  packageName   = $env:ChocolateyPackageName
  unzipLocation = $toolsDir
  url           = "https://repo1.maven.org/maven2/org/asciidoctor/asciidoctorj-jruby-cli/$adocjVersion/asciidoctorj-jruby-cli-$adocjVersion-bin.zip"
  checksum      = '@CHECKSUM@'
  checksumType  = 'sha256'
}

Install-ChocolateyZipPackage @packageArgs

Install-BinFile -Name 'asciidoctorj' -Path "$toolsDir\asciidoctorj-jruby-cli-$adocjVersion\bin\asciidoctorj.bat"
