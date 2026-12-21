package com.michaelflisar.lumberjack;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public enum FileLoggingMode {
    DAILY_ROLLOVER("%d"),
    MONTHLY_ROLLOVER("%d{yyyy/MM}/"),
    WEEKLY_ROLLOVER("%d{yyyy-ww}"),
    FILE_SIZE_ROLLOVER("%i");

    private String fileNamePattern;

    FileLoggingMode(String str) {
        this.fileNamePattern = str;
    }

    public String getFileNamePattern() {
        return this.fileNamePattern;
    }
}
