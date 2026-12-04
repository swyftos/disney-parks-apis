package com.appdynamics.eumagent.runtime;

import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@DontObfuscate
public interface CrashReportCallback {
    void onCrashesReported(Collection<CrashReportSummary> collection);
}
