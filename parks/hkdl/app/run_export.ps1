param(
    [string]$ResearchRoot = (Join-Path $env:TEMP 'disney-parks-research')
)

$ErrorActionPreference = 'Stop'
$dexRoot = Join-Path $ResearchRoot 'hkdl-dex'
$java = Join-Path $ResearchRoot 'jdk-21.0.13.1+2\bin\java.exe'
$jar = 'C:\Users\elia\Desktop\jadx-gui-1.5.6-with-jre-win\lib\jadx-gui-1.5.6-all.jar'
$sourceRoot = Join-Path $PSScriptRoot 'src\main\java'
$logRoot = Join-Path $PSScriptRoot 'jadx-logs'
New-Item -ItemType Directory -Force -Path $sourceRoot, $logRoot | Out-Null

function Get-DexNumber($file) {
    if ($file.BaseName -eq 'classes') { return 1 }
    if ($file.BaseName -match '^classes(\d+)$') { return [int]$Matches[1] }
    throw "Unexpected DEX name: $($file.Name)"
}

foreach ($dex in (Get-ChildItem -LiteralPath $dexRoot -Filter '*.dex' | Sort-Object { Get-DexNumber $_ })) {
    $marker = Join-Path $logRoot ($dex.BaseName + '.exit.txt')
    if (Test-Path -LiteralPath $marker) {
        $previous = (Get-Content -LiteralPath $marker -Raw).Trim()
        if ($previous -eq '0' -or $previous -eq '3') { continue }
    }
    $log = Join-Path $logRoot ($dex.BaseName + '.log')
    & $java -Xmx1500m -cp $jar jadx.cli.JadxCLI --no-res --show-bad-code --threads-count 1 -ds $sourceRoot $dex.FullName *> $log
    $result = $LASTEXITCODE
    Set-Content -LiteralPath $marker -Value $result
    Write-Output "$($dex.Name): $result"
}
