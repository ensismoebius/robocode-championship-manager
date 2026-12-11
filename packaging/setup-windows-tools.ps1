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

# Downloads showing how much arrived (Invoke-WebRequest with its progress bar is very slow in PowerShell 5.1)
function Download($url, $file) {
    $request = [Net.HttpWebRequest]::Create($url)
    $request.UserAgent = 'robocode-championship-manager'
    $response = $request.GetResponse()
    $total = $response.ContentLength
    $in = $response.GetResponseStream()
    $out = [IO.File]::Create($file)
    try {
        $buffer = New-Object byte[] 262144
        $done = 0L
        $clock = [Diagnostics.Stopwatch]::StartNew()
        $shown = -1000
        while (($read = $in.Read($buffer, 0, $buffer.Length)) -gt 0) {
            $out.Write($buffer, 0, $read)
            $done += $read
            if ($clock.ElapsedMilliseconds - $shown -ge 500) {
                $shown = $clock.ElapsedMilliseconds
                Write-Host ("`r  " + (Download-Text $done $total $clock.Elapsed.TotalSeconds)) -NoNewline
            }
        }
        Write-Host ("`r  " + (Download-Text $done $total $clock.Elapsed.TotalSeconds) + 'done')
    } finally { $out.Close(); $in.Close(); $response.Close() }
}

function Download-Text([long]$done, [long]$total, [double]$seconds) {
    $mb = $done / 1MB
    $speed = if ($seconds -gt 0) { $mb / $seconds } else { 0 }
    if ($total -gt 0) { return ('{0,6:N1} of {1:N1} MB ({2,3}%)  {3:N1} MB/s   ' -f $mb, ($total / 1MB), [int](100 * $done / $total), $speed) }
    return ('{0,6:N1} MB  {1:N1} MB/s   ' -f $mb, $speed)
}

# Downloads the zip and leaves its content in $tools\$name; the zip may have one folder around everything
function Install-Tool($name, $check, $url, [switch]$flat) {
    if (Test-Path "$tools\$name\$check") { Write-Host "$name already there ($tools\$name)"; return }
    Write-Host "Downloading $name..."
    $zip = "$tools\$name.zip"
    $part = "$tools\$name.part"
    Download $url $zip
    Remove-Item -Recurse -Force $part, "$tools\$name" -ErrorAction SilentlyContinue
    Write-Host "Extracting $name into $tools\$name..."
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
    Download 'https://github.com/robo-code/robocode/releases/download/v1.12.0/robocode-1.12.0-setup.jar' $zip
    Write-Host "Extracting robocode into $RobocodeHome..."
    Expand-Archive -Path $zip -DestinationPath $RobocodeHome
    Remove-Item $zip
    if (-not (Test-Path "$RobocodeHome\libs\robocode.jar")) { throw 'robocode was not installed' }
}
Write-Host "Tools ready"
