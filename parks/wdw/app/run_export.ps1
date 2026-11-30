param(
    [string]$JdkRoot = (Join-Path $env:TEMP 'disney-parks-research\jdk-21.0.13.1+2'),
    [string]$JadxJar = 'C:\Users\elia\Desktop\jadx-gui-1.5.6-with-jre-win\lib\jadx-gui-1.5.6-all.jar',
    [string]$DexRoot = (Join-Path $env:TEMP 'disney-parks-research\wdw-all-dex')
)

$ErrorActionPreference = 'Stop'
$appRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$outputRoot = Join-Path $appRoot 'src\main\java'
$logRoot = Join-Path $appRoot 'jadx-logs'
$statusPath = Join-Path $appRoot 'export-status.log'
$java = Join-Path $JdkRoot 'bin\java.exe'

foreach ($path in @($java, $JadxJar, $DexRoot)) {
    if (-not (Test-Path -LiteralPath $path)) { throw "Missing export input: $path" }
}

# Do not overlap a live WDW export from another shell.
$active = Get-CimInstance Win32_Process -Filter "name = 'java.exe'" |
    Where-Object { $_.CommandLine -and $_.CommandLine.Contains('wdw-all-dex') }
if ($active) { throw 'A WDW JADX process is already running.' }

New-Item -ItemType Directory -Force -Path $outputRoot, $logRoot | Out-Null
$dexes = Get-ChildItem -LiteralPath $DexRoot -Filter '*.dex' |
    Sort-Object @{ Expression = { if ($_.BaseName -eq 'classes') { 1 } else { [int]($_.BaseName -replace 'classes', '') } } }

foreach ($dex in $dexes) {
    $log = Join-Path $logRoot ($dex.BaseName + '.log')
    if (Test-Path -LiteralPath $log) {
        $complete = Select-String -LiteralPath $log -Pattern 'INFO  - done', 'finished with errors' -Quiet
        if ($complete) { continue }
    }
    & $java -Xmx1500m -cp $JadxJar jadx.cli.JadxCLI --no-res --show-bad-code --threads-count 2 -ds $outputRoot $dex.FullName *> $log
    Add-Content -LiteralPath $statusPath -Value ("{0}: exit {1}" -f $dex.Name, $LASTEXITCODE)
}

$completed = @(Get-ChildItem -LiteralPath $logRoot -Filter '*.log' | Where-Object {
    Select-String -LiteralPath $_.FullName -Pattern 'INFO  - done', 'finished with errors' -Quiet
}).Count
Add-Content -LiteralPath $statusPath -Value ("Completed {0}/{1} DEX logs" -f $completed, $dexes.Count)
