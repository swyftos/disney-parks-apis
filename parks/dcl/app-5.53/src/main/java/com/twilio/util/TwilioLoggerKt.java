package com.twilio.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TwilioLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u0015\u0010\u0006\u001a\u00020\u0007*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"logWriter", "Lcom/twilio/util/LogWriter;", "getLogWriter", "()Lcom/twilio/util/LogWriter;", "setLogWriter", "(Lcom/twilio/util/LogWriter;)V", "logger", "Lcom/twilio/util/TwilioLogger;", "", "getLogger", "(Ljava/lang/Object;)Lcom/twilio/util/TwilioLogger;", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class TwilioLoggerKt {
    private static LogWriter logWriter = LogWriterImpl.INSTANCE;

    public static final LogWriter getLogWriter() {
        return logWriter;
    }

    public static final void setLogWriter(LogWriter logWriter2) {
        Intrinsics.checkNotNullParameter(logWriter2, "<set-?>");
        logWriter = logWriter2;
    }

    public static final TwilioLogger getLogger(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return TwilioLogger.INSTANCE.getLogger(Reflection.getOrCreateKotlinClass(obj.getClass()));
    }
}
