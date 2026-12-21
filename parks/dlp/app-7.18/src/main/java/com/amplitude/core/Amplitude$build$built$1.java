package com.amplitude.core;

import com.amplitude.id.IdentityConfiguration;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class Amplitude$build$built$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Amplitude $amplitude;
    int label;
    final /* synthetic */ Amplitude this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Amplitude$build$built$1(Amplitude amplitude, Amplitude amplitude2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = amplitude;
        this.$amplitude = amplitude2;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new Amplitude$build$built$1(this.this$0, this.$amplitude, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Amplitude amplitude = this.this$0;
            amplitude.storage = StorageProvider.getStorage$default(amplitude.getConfiguration().getStorageProvider(), this.$amplitude, null, 2, null);
            Amplitude amplitude2 = this.this$0;
            amplitude2.identifyInterceptStorage = amplitude2.getConfiguration().getIdentifyInterceptStorageProvider().getStorage(this.$amplitude, "amplitude-identify-intercept");
            IdentityConfiguration identityConfigurationCreateIdentityConfiguration = this.this$0.createIdentityConfiguration();
            Amplitude amplitude3 = this.this$0;
            amplitude3.identityStorage = amplitude3.getConfiguration().getIdentityStorageProvider().getIdentityStorage(identityConfigurationCreateIdentityConfiguration);
            Amplitude amplitude4 = this.$amplitude;
            this.label = 1;
            if (amplitude4.buildInternal(identityConfigurationCreateIdentityConfiguration, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }
}
