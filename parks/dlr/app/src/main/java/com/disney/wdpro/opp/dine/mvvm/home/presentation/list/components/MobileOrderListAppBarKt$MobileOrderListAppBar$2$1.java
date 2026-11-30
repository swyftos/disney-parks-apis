package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarKt$MobileOrderListAppBar$2$1", f = "MobileOrderListAppBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MobileOrderListAppBarKt$MobileOrderListAppBar$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.ui.focus.k $focusRequester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileOrderListAppBarKt$MobileOrderListAppBar$2$1(androidx.compose.ui.focus.k kVar, Continuation<? super MobileOrderListAppBarKt$MobileOrderListAppBar$2$1> continuation) {
        super(2, continuation);
        this.$focusRequester = kVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileOrderListAppBarKt$MobileOrderListAppBar$2$1(this.$focusRequester, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        androidx.compose.ui.focus.k.g(this.$focusRequester, 0, 1, (Object) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
