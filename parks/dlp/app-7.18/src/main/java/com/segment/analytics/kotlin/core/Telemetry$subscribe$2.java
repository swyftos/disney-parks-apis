package com.segment.analytics.kotlin.core;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
/* synthetic */ class Telemetry$subscribe$2 extends FunctionReferenceImpl implements Function2, SuspendFunction {
    Telemetry$subscribe$2(Object obj) {
        super(2, obj, Telemetry.class, "systemUpdate", "systemUpdate(Lcom/segment/analytics/kotlin/core/System;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final Object invoke(System system, Continuation continuation) {
        return ((Telemetry) ((CallableReference) this).receiver).systemUpdate(system, continuation);
    }
}
