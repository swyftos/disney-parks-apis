package com.disney.wdpro.glimmer.manager;

import androidx.lifecycle.Lifecycle;
import com.disney.wdpro.glimmer.action.GlimmerAction;
import com.disney.wdpro.glimmer.action.listener.GlimmerListener;
import com.disney.wdpro.support.exception.ExceptionHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class CocosJSManager$registerJSCallback$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ GlimmerAction $action;
    final /* synthetic */ String $arg1;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ GlimmerListener $listener;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CocosJSManager$registerJSCallback$1$1$1(Lifecycle lifecycle, GlimmerAction glimmerAction, String str, GlimmerListener glimmerListener, Continuation continuation) {
        super(2, continuation);
        this.$lifecycle = lifecycle;
        this.$action = glimmerAction;
        this.$arg1 = str;
        this.$listener = glimmerListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CocosJSManager$registerJSCallback$1$1$1(this.$lifecycle, this.$action, this.$arg1, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CocosJSManager$registerJSCallback$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            try {
                this.$action.onAction(this.$arg1, this.$listener);
            } catch (Exception e) {
                ExceptionHandler.normal(e);
            }
        }
        return Unit.INSTANCE;
    }
}
