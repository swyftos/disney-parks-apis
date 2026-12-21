package com.segment.analytics.kotlin.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
/* synthetic */ class Telemetry$errorHandler$1 extends FunctionReferenceImpl implements Function1 {
    public static final Telemetry$errorHandler$1 INSTANCE = new Telemetry$errorHandler$1();

    Telemetry$errorHandler$1() {
        super(1, TelemetryKt.class, "logError", "logError(Ljava/lang/Throwable;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "p0");
        TelemetryKt.logError(th);
    }
}
