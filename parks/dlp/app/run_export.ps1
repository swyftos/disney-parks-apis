param(
    [string]$ResearchRoot = (Join-Path $env:TEMP 'disney-parks-research'),
    [string]$JadxJar = 'C:\Users\elia\Desktop\jadx-gui-1.5.6-with-jre-win\lib\jadx-gui-1.5.6-all.jar',
    [string]$Java = 'C:\Users\elia\rea-tools\jdk-21\bin\java.exe',
    [string]$Heap = '1500m'
)

$ErrorActionPreference = 'Stop'
$AppRoot = Split-Path -Parent $PSCommandPath
$Park = Split-Path -Leaf (Split-Path -Parent $AppRoot)
$DexRoot = Join-Path $ResearchRoot "$Park-dex"
$Sources = Join-Path $AppRoot 'src\main\java'
$Logs = Join-Path $AppRoot 'jadx-logs'
$Status = Join-Path $Logs 'status.tsv'
New-Item -ItemType Directory -Force -Path $Sources, $Logs | Out-Null

$dexFiles = Get-ChildItem -LiteralPath $DexRoot -Filter 'classes*.dex' |
    Sort-Object { if ($_.BaseName -eq 'classes') { 1 } else { [int]($_.BaseName -replace 'classes', '') } }

foreach ($dex in $dexFiles) {
    $name = $dex.Name
    $done = if (Test-Path $Status) { Get-Content $Status } else { @() }
    if ($done | Where-Object { $_.StartsWith("$name`t") }) { continue }
    $log = Join-Path $Logs "$name.log"
    & $Java "-Xmx$Heap" -cp $JadxJar jadx.cli.JadxCLI --no-res --threads-count 1 --show-bad-code -ds $Sources $dex.FullName *> $log
    Add-Content -LiteralPath $Status -Value "$name`t$LASTEXITCODE"
}
