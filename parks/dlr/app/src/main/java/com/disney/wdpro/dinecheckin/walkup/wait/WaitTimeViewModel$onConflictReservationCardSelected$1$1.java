package com.disney.wdpro.dinecheckin.walkup.wait;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.wait.WaitTimeViewModel$onConflictReservationCardSelected$1$1", f = "WaitTimeViewModel.kt", i = {}, l = {655}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class WaitTimeViewModel$onConflictReservationCardSelected$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ x $it;
    int label;
    final /* synthetic */ WaitTimeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WaitTimeViewModel$onConflictReservationCardSelected$1$1(WaitTimeViewModel waitTimeViewModel, x xVar, Continuation<? super WaitTimeViewModel$onConflictReservationCardSelected$1$1> continuation) {
        super(2, continuation);
        this.this$0 = waitTimeViewModel;
        this.$it = xVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WaitTimeViewModel$onConflictReservationCardSelected$1$1(this.this$0, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WaitTimeViewModel waitTimeViewModel = this.this$0;
            x xVar = this.$it;
            this.label = 1;
            if (waitTimeViewModel.buildModelAndDisplay(xVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
