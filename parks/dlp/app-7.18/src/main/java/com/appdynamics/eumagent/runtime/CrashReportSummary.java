package com.appdynamics.eumagent.runtime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DontObfuscate
public class CrashReportSummary {
    public final String crashId;
    public final String exceptionClass;
    public final String exceptionMessage;

    public CrashReportSummary(String str, String str2, String str3) {
        this.crashId = str;
        this.exceptionClass = str2;
        this.exceptionMessage = str3;
    }
}
