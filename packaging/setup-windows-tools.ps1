# Installs, if missing, the tools packaging\build-installer.ps1 needs, as portable copies in C:\rcm-tools:
# JDK 21 (Temurin), Maven and WiX Toolset 3. Nothing is installed in Windows itself; after it, put these folders in the PATH:
# C:\rcm-tools\jdk\bin, C:\rcm-tools\maven\bin and C:\rcm-tools\wix (and set JAVA_HOME to C:\rcm-tools\jdk).
# run.bat uses it too, to install only what is missing (-Only jdk,maven,robocode) in its own folder (-Tools).
# Usage: powershell -ExecutionPolicy Bypass -File packaging\setup-windows-tools.ps1
param([string]$Tools = 'C:\rcm-tools', [string[]]$Only = @('jdk', 'maven', 'wix'), [string]$RobocodeHome = "$env:USERPROFILE\robocode")
$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
# powershell -File gives a list written with commas as a single text
$Only = $Only -split ','
New-Item -ItemType Directory -Force $tools | Out-Null

# Downloads the zip and leaves its content in $tools\$name; the zip may have one folder around everything
function Install-Tool($name, $check, $url, [switch]$flat) {
    if (Test-Path "$tools\$name\$check") { Write-Host "$name already there"; return }
    Write-Host "Downloading $name..."
    $zip = "$tools\$name.zip"
    $part = "$tools\$name.part"
    Invoke-WebRequest -UseBasicParsing -Uri $url -OutFile $zip
    Remove-Item -Recurse -Force $part, "$tools\$name" -ErrorAction SilentlyContinue
    Expand-Archive -Path $zip -DestinationPath $part -Force
    $inner = @(Get-ChildItem $part)
    if (-not $flat -and $inner.Count -eq 1 -and $inner[0].PSIsContainer) {
        Move-Item $inner[0].FullName "$tools\$name"
        Remove-Item -Recurse -Force $part
    } else {
        Move-Item $part "$tools\$name"
    }
    Remove-Item $zip
    if (-not (Test-Path "$tools\$name\$check")) { throw "$name was not installed: $check not found" }
}

if ($Only -contains 'jdk') { Install-Tool 'jdk' 'bin\jpackage.exe' 'https://api.adoptium.net/v3/binary/latest/21/ga/windows/x64/jdk/hotspot/normal/eclipse' }
if ($Only -contains 'maven') { Install-Tool 'maven' 'bin\mvn.cmd' 'https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip' }
if ($Only -contains 'wix') { Install-Tool 'wix' 'candle.exe' 'https://github.com/wixtoolset/wix3/releases/download/wix3141rtm/wix314-binaries.zip' -flat }
if ($Only -contains 'robocode') {
    # The setup jar holds the files of Robocode as they are installed: extracting it needs no window
    if (Test-Path $RobocodeHome) { throw "$RobocodeHome exists but is not a Robocode folder: it was left as it is" }
    Write-Host 'Downloading robocode...'
    $zip = "$Tools\robocode.zip"
    Invoke-WebRequest -UseBasicParsing -Uri 'https://github.com/robo-code/robocode/releases/download/v1.12.0/robocode-1.12.0-setup.jar' -OutFile $zip
    Expand-Archive -Path $zip -DestinationPath $RobocodeHome
    Remove-Item $zip
    if (-not (Test-Path "$RobocodeHome\libs\robocode.jar")) { throw 'robocode was not installed' }
}
Write-Host "Tools ready"
