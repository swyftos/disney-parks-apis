package com.looksery.sdk.exception;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.snap.camerakit.internal.ej1;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class LookserySdkException extends RuntimeException {
    private final Report mReport;

    public static class Report {
        final Throwable cause;
        final String lensId;
        final String nativeBacktrace;
        final String nativeName;
        final String reason;
        final String upcomingLensId;

        public Report(String str, String str2, String str3, String str4, String str5, Throwable th) {
            this.nativeName = str;
            this.reason = str2;
            this.lensId = str3;
            this.upcomingLensId = str4;
            this.nativeBacktrace = str5;
            this.cause = th;
        }
    }

    public LookserySdkException(Report report) {
        StringBuilder sb = new StringBuilder("lensId: ");
        sb.append(report.lensId);
        sb.append(", upcomingLensId: ");
        sb.append(report.upcomingLensId);
        sb.append("\ndetails: ");
        sb.append(report.nativeName);
        sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sb.append(report.reason);
        sb.append("\nbacktrace:\n");
        super(ej1.a(sb, report.nativeBacktrace, "\n"));
        Throwable th = report.cause;
        if (th != null) {
            initCause(th);
        }
        this.mReport = report;
    }

    public String getExceptionName() {
        return this.mReport.nativeName;
    }

    public String getExceptionReason() {
        return this.mReport.reason;
    }

    public String getLensId() {
        return this.mReport.lensId;
    }

    public String getNativeBacktrace() {
        return this.mReport.nativeBacktrace;
    }

    public String getUpcomingLensId() {
        return this.mReport.upcomingLensId;
    }
}
