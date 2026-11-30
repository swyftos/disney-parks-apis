package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import c1.h8;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$closeSwipeActions$1$1$1", f = "MobileOrderSwipeableCartItem.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$closeSwipeActions$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ h8<lq.j> $swipeState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$closeSwipeActions$1$1$1(h8<lq.j> h8Var, Continuation<? super MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$closeSwipeActions$1$1$1> continuation) {
        super(2, continuation);
        this.$swipeState = h8Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileOrderSwipeableCartItemKt$MobileOrderSwipeableCartItem$closeSwipeActions$1$1$1(this.$swipeState, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            h8<lq.j> h8Var = this.$swipeState;
            this.label = 1;
            if (lq.h.i(h8Var, this) == coroutine_suspended) {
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
