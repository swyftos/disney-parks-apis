package com.disney.wdpro.glimmer.ui.main;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerMainActivity$loginResultLauncher$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ GlimmerMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerMainActivity$loginResultLauncher$1$1(GlimmerMainActivity glimmerMainActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerMainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerMainActivity$loginResultLauncher$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerMainActivity$loginResultLauncher$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            GlimmerMainActivity$loginResultLauncher$1$1$token$1 glimmerMainActivity$loginResultLauncher$1$1$token$1 = new GlimmerMainActivity$loginResultLauncher$1$1$token$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, glimmerMainActivity$loginResultLauncher$1$1$token$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.accessTokenCallback((String) obj);
        return Unit.INSTANCE;
    }
}
