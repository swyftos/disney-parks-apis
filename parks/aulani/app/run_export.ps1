param(
    [string]$JadxJar = 'C:\Users\elia\Desktop\jadx-gui-1.5.6-with-jre-win\lib\jadx-gui-1.5.6-all.jar',
    [string]$JavaExe = (Join-Path $env:TEMP 'disney-parks-research\jdk-21.0.13.1+2\bin\java.exe')
)

$appDir = $PSScriptRoot
$dexDir = Join-Path $appDir 'src\main\dex'
$javaDir = Join-Path $appDir 'src\main\java'
New-Item -ItemType Directory -Force -Path $javaDir | Out-Null

foreach ($dex in (Get-ChildItem -LiteralPath $dexDir -Filter '*.dex' | Sort-Object Name)) {
    $simpleMode = $dex.Name -eq 'classes.dex'
    $logName = if ($simpleMode) { 'classes.simple.jadx.log' } else { $dex.BaseName + '.jadx.log' }
    $log = Join-Path $appDir $logName
    if (Test-Path -LiteralPath $log) {
        $finished = Select-String -LiteralPath $log -Pattern 'INFO  - done|ERROR - finished with errors' -Quiet
        if ($finished) { continue }
    }
    if ($simpleMode) {
        & $JavaExe -Xmx1500m -cp $JadxJar jadx.cli.JadxCLI --no-res --threads-count 1 --show-bad-code -m simple -ds $javaDir $dex.FullName *> $log
    } else {
        & $JavaExe -Xmx1500m -cp $JadxJar jadx.cli.JadxCLI --no-res --threads-count 1 --show-bad-code -ds $javaDir $dex.FullName *> $log
    }
    Add-Content -LiteralPath (Join-Path $appDir 'status.tsv') -Value ($dex.Name + "`t" + $LASTEXITCODE)
}
