package com.segment.analytics.kotlin.android.plugins;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
final class AndroidContextPlugin$loadDeviceId$1$task$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $collectDeviceId;
    final /* synthetic */ String $fallbackDeviceId;
    int label;
    final /* synthetic */ AndroidContextPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidContextPlugin$loadDeviceId$1$task$1(AndroidContextPlugin androidContextPlugin, boolean z, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = androidContextPlugin;
        this.$collectDeviceId = z;
        this.$fallbackDeviceId = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new AndroidContextPlugin$loadDeviceId$1$task$1(this.this$0, this.$collectDeviceId, this.$fallbackDeviceId, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.getDeviceId$android_release(this.$collectDeviceId, this.$fallbackDeviceId);
    }
}
