package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.IsGuestOnPropertyUseCase;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/IsGuestOnPropertyUseCase$OnPropertyResult;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1", f = "MobileOrderHomeMapWidgetViewModel.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1 extends SuspendLambda implements Function2<p0, Continuation<? super IsGuestOnPropertyUseCase.OnPropertyResult>, Object> {
    int label;
    final /* synthetic */ MobileOrderHomeMapWidgetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1(MobileOrderHomeMapWidgetViewModel mobileOrderHomeMapWidgetViewModel, Continuation<? super MobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1> continuation) {
        super(2, continuation);
        this.this$0 = mobileOrderHomeMapWidgetViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileOrderHomeMapWidgetViewModel$recenterMap$1$onPropertyResult$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        IsGuestOnPropertyUseCase isGuestOnPropertyUseCase = this.this$0.useCases.isGuestOnPropertyUseCase();
        this.label = 1;
        Object onPropertyResult = isGuestOnPropertyUseCase.getOnPropertyResult(this);
        return onPropertyResult == coroutine_suspended ? coroutine_suspended : onPropertyResult;
    }

    public final Object invoke(p0 p0Var, Continuation<? super IsGuestOnPropertyUseCase.OnPropertyResult> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
