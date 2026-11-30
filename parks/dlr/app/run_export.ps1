param(
    [string]$ResearchRoot = (Join-Path $env:TEMP 'disney-parks-research'),
    [string]$JadxJar = 'C:\Users\elia\Desktop\jadx-gui-1.5.6-with-jre-win\lib\jadx-gui-1.5.6-all.jar'
)

$ErrorActionPreference = 'Stop'
$Java = Join-Path $ResearchRoot 'jdk-21.0.13.1+2\bin\java.exe'
$DexRoot = Join-Path $ResearchRoot 'dlr-dex'
$AppRoot = Split-Path -Parent $PSCommandPath
$Sources = Join-Path $AppRoot 'src\main\java'
$Logs = Join-Path $AppRoot 'jadx-logs'
$Status = Join-Path $Logs 'status.tsv'
New-Item -ItemType Directory -Force -Path $Sources, $Logs | Out-Null

foreach ($i in 1..35) {
    $name = if ($i -eq 1) { 'classes.dex' } else { "classes$i.dex" }
    $done = if (Test-Path $Status) { Get-Content $Status } else { @() }
    if ($done | Where-Object { $_.StartsWith("$name`t") }) { continue }
    $dex = Join-Path $DexRoot $name
    $log = Join-Path $Logs "$name.log"
    & $Java -Xmx1500m -cp $JadxJar jadx.cli.JadxCLI --no-res --threads-count 1 --show-bad-code -ds $Sources $dex *> $log
    Add-Content -LiteralPath $Status -Value "$name`t$LASTEXITCODE"
}
