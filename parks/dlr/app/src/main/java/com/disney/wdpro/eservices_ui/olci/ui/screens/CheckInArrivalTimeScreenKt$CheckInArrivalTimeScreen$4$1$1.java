package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeScreenState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1", f = "CheckInArrivalTimeScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ kotlinx.coroutines.p0 $scope;
    final /* synthetic */ androidx.compose.foundation.w2 $scrollState;
    final /* synthetic */ ArrivalTimeScreenState $state;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1$1", f = "CheckInArrivalTimeScreen.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.foundation.w2 $scrollState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(androidx.compose.foundation.w2 w2Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$scrollState = w2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$scrollState, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.w2 w2Var = this.$scrollState;
                this.label = 1;
                if (androidx.compose.foundation.w2.k(w2Var, 0, (a0.k) null, this, 2, (Object) null) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1(ArrivalTimeScreenState arrivalTimeScreenState, kotlinx.coroutines.p0 p0Var, androidx.compose.foundation.w2 w2Var, Continuation<? super CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1> continuation) {
        super(2, continuation);
        this.$state = arrivalTimeScreenState;
        this.$scope = p0Var;
        this.$scrollState = w2Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInArrivalTimeScreenKt$CheckInArrivalTimeScreen$4$1$1(this.$state, this.$scope, this.$scrollState, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$state.getShowError()) {
            kotlinx.coroutines.i.d(this.$scope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(this.$scrollState, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
