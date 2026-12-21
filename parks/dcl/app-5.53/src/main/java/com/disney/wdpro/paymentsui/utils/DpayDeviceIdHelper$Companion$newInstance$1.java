package com.disney.wdpro.paymentsui.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: DpayDeviceIdHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper$Companion", f = "DpayDeviceIdHelper.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {127, 136, 150}, m = "newInstance", n = {"logger", "instance", "metrics", "$this$newInstance_u24lambda_u241", "startTime", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u241", "startTime", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u241", "startTime"}, s = {"L$0", "L$1", "L$2", "L$4", "J$0", "L$0", "L$1", "L$2", "L$4", "J$0", "L$0", "L$1", "L$2", "L$4", "J$0"})
final class DpayDeviceIdHelper$Companion$newInstance$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DpayDeviceIdHelper.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DpayDeviceIdHelper$Companion$newInstance$1(DpayDeviceIdHelper.Companion companion, Continuation<? super DpayDeviceIdHelper$Companion$newInstance$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        return this.this$0.newInstance(null, null, this);
    }
}
