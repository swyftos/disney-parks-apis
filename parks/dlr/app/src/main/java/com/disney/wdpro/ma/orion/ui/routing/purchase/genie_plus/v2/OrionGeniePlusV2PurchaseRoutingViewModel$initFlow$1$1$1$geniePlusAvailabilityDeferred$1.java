package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusV2PurchaseRoutingFragmentNavData;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1", f = "OrionGeniePlusV2PurchaseRoutingViewModel.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusAvailability>>, Object> {
    final /* synthetic */ OrionGeniePlusV2PurchaseRoutingFragmentNavData $navData;
    int label;
    final /* synthetic */ OrionGeniePlusV2PurchaseRoutingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1(OrionGeniePlusV2PurchaseRoutingViewModel orionGeniePlusV2PurchaseRoutingViewModel, OrionGeniePlusV2PurchaseRoutingFragmentNavData orionGeniePlusV2PurchaseRoutingFragmentNavData, Continuation<? super OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = orionGeniePlusV2PurchaseRoutingViewModel;
        this.$navData = orionGeniePlusV2PurchaseRoutingFragmentNavData;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionGeniePlusV2PurchaseRoutingViewModel$initFlow$1$1$1$geniePlusAvailabilityDeferred$1(this.this$0, this.$navData, continuation);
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
        OrionGeniePlusAvailabilityUseCase orionGeniePlusAvailabilityUseCase = this.this$0.geniePlusAvailabilityUseCase;
        LocalDate date = this.$navData.getDate();
        String orderId = this.$navData.getOrderId();
        this.label = 1;
        Object objInvoke = orionGeniePlusAvailabilityUseCase.invoke(date, orderId, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGeniePlusAvailability>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
