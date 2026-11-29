param([Parameter(Mandatory=$true)][string]$TaczJar)
$ErrorActionPreference = 'Stop'
Set-Location (Join-Path $PSScriptRoot '..')
if (-not (Test-Path -LiteralPath $TaczJar -PathType Leaf)) { throw "TaCZ JAR not found: $TaczJar" }
$source = (Resolve-Path -LiteralPath $TaczJar).Path
New-Item -ItemType Directory -Force libs | Out-Null
$dest = Join-Path (Get-Location) 'libs/tacz-dev.jar'
if ($source -ne $dest) { Copy-Item -LiteralPath $source -Destination $dest -Force }
java -version
if ($LASTEXITCODE -ne 0) { throw 'Java unavailable' }
$gradle = if (Test-Path './gradlew.bat') { './gradlew.bat' } else { 'gradle' }
& $gradle --version
if ($LASTEXITCODE -ne 0) { throw 'Gradle unavailable' }
& $gradle clean build --stacktrace 2>&1 | Tee-Object -FilePath build-output.log
if ($LASTEXITCODE -ne 0) { throw 'Build failed; see build-output.log' }
Get-ChildItem build/libs/*.jar
