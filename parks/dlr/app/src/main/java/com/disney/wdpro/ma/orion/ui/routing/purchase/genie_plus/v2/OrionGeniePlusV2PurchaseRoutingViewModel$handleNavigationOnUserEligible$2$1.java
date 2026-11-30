package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import zm0.d0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel$handleNavigationOnUserEligible$2$1", f = "OrionGeniePlusV2PurchaseRoutingViewModel.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionGeniePlusV2PurchaseRoutingViewModel$handleNavigationOnUserEligible$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OrionCommonScreenContentV2 $orionCommonScreenContentV2;
    final /* synthetic */ OrionGeniePlusV2PurchaseRoutingViewModel $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionGeniePlusV2PurchaseRoutingViewModel$handleNavigationOnUserEligible$2$1(OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel, OrionCommonScreenContentV2 orionCommonScreenContentV2, Continuation<? super OrionGeniePlusV2PurchaseRoutingViewModel$handleNavigationOnUserEligible$2$1> continuation) {
        super(2, continuation);
        this.$this_run = orionGeniePlusV2PurchaseRoutingViewModel;
        this.$orionCommonScreenContentV2 = orionCommonScreenContentV2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionGeniePlusV2PurchaseRoutingViewModel$handleNavigationOnUserEligible$2$1(this.$this_run, this.$orionCommonScreenContentV2, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d0 d0Var = this.$this_run._state;
            OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Failure failure = new OrionGeniePlusV2PurchaseRoutingViewModel.UIState.Failure("Failed getting data", new OrionGeniePlusV2PurchaseRoutingViewModel.FailureMessageContent(this.$orionCommonScreenContentV2.getLoadingFailedError().getTitle(), this.$orionCommonScreenContentV2.getLoadingFailedError().getDescription(), this.$orionCommonScreenContentV2.getLoadingFailedError().getRetryLinkText()), MAStackTraceAtCurrentLocation.Companion.getThrowable());
            this.label = 1;
            if (d0Var.emit(failure, this) == coroutine_suspended) {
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
