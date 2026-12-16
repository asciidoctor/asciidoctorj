$ErrorActionPreference = 'Stop'

$adocjVersion = '@VERSION@'
$toolsDir     = Split-Path -Parent $MyInvocation.MyCommand.Definition

# both packages provide the asciidoctorj command
if (Test-Path (Join-Path $env:ChocolateyInstall 'lib\asciidoctorj-jruby')) {
  throw 'The package asciidoctorj-jruby (JRuby implementation) is installed and provides the asciidoctorj command. Uninstall it first: choco uninstall asciidoctorj-jruby'
}
# before 4.0.0, the package asciidoctorj installed the JRuby implementation
# from 4.0.0, it is deprecated and has no tools directory, since it only depends on asciidoctorj-jruby
if (Test-Path (Join-Path $env:ChocolateyInstall 'lib\asciidoctorj\tools\chocolateyinstall.ps1')) {
  throw 'The package asciidoctorj (JRuby implementation, before 4.0.0) is installed and provides the asciidoctorj command. Uninstall it first: choco uninstall asciidoctorj'
}

$packageArgs = @{
  packageName   = $env:ChocolateyPackageName
  unzipLocation = $toolsDir
  url           = "https://repo1.maven.org/maven2/org/asciidoctor/asciidoctorj-java-cli/$adocjVersion/asciidoctorj-java-cli-$adocjVersion-bin.zip"
  checksum      = '@CHECKSUM@'
  checksumType  = 'sha256'
}

Install-ChocolateyZipPackage @packageArgs

Install-BinFile -Name 'asciidoctorj' -Path "$toolsDir\asciidoctorj-java-cli-$adocjVersion\bin\asciidoctorj.bat"
