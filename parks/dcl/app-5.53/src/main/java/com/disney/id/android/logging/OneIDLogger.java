package com.disney.id.android.logging;

import android.util.Log;
import com.braze.Constants;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneID;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIDLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ)\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ)\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\rR\"\u0010\u0013\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/logging/OneIDLogger;", "Lcom/disney/id/android/logging/Logger;", "<init>", "()V", "", "tag", "(Ljava/lang/String;)Ljava/lang/String;", "logTag", InAppMessageBase.MESSAGE, "", "throwable", "", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "w", "i", Constants.BRAZE_PUSH_NOTIFICATION_SOUND_DEFAULT_VALUE, "wtf", "Lcom/disney/id/android/OneID$LogLevel;", "logLevel", "Lcom/disney/id/android/OneID$LogLevel;", "getLogLevel", "()Lcom/disney/id/android/OneID$LogLevel;", "setLogLevel", "(Lcom/disney/id/android/OneID$LogLevel;)V", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class OneIDLogger implements Logger {
    private static final OneID.LogLevel DEFAULT_LOG_LEVEL = OneID.LogLevel.ERROR;
    private OneID.LogLevel logLevel = DEFAULT_LOG_LEVEL;

    @Override // com.disney.id.android.logging.Logger
    public OneID.LogLevel getLogLevel() {
        return this.logLevel;
    }

    @Override // com.disney.id.android.logging.Logger
    public void setLogLevel(OneID.LogLevel logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "<set-?>");
        this.logLevel = logLevel;
    }

    private final String tag(String tag) {
        return "OneID:" + tag;
    }

    @Override // com.disney.id.android.logging.Logger
    public void e(String logTag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        if (getLogLevel().compareTo(OneID.LogLevel.ERROR) >= 0) {
            LogInstrumentation.e(tag(logTag), message, throwable);
        }
    }

    @Override // com.disney.id.android.logging.Logger
    public void w(String logTag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        if (getLogLevel().compareTo(OneID.LogLevel.WARN) >= 0) {
            LogInstrumentation.w(tag(logTag), message, throwable);
        }
    }

    @Override // com.disney.id.android.logging.Logger
    public void i(String logTag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        if (getLogLevel().compareTo(OneID.LogLevel.INFO) >= 0) {
            LogInstrumentation.i(tag(logTag), message, throwable);
        }
    }

    @Override // com.disney.id.android.logging.Logger
    public void d(String logTag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        if (getLogLevel().compareTo(OneID.LogLevel.DEBUG) >= 0) {
            LogInstrumentation.d(tag(logTag), message, throwable);
        }
    }

    @Override // com.disney.id.android.logging.Logger
    public void wtf(String logTag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        Log.wtf(tag(logTag), message, throwable);
    }
}
