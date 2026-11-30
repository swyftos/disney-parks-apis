package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupMaterialResult;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.VendedOrderDetailsViewModel$loadBarcode$2$result$1$2", f = "VendedOrderDetailsViewModel.kt", i = {}, l = {353}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class VendedOrderDetailsViewModel$loadBarcode$2$result$1$2 extends SuspendLambda implements Function1<Continuation<? super FoodPodPickupMaterialResult>, Object> {
    final /* synthetic */ String $locationId;
    final /* synthetic */ String $orderId;
    int label;
    final /* synthetic */ VendedOrderDetailsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendedOrderDetailsViewModel$loadBarcode$2$result$1$2(VendedOrderDetailsViewModel vendedOrderDetailsViewModel, String str, String str2, Continuation<? super VendedOrderDetailsViewModel$loadBarcode$2$result$1$2> continuation) {
        super(1, continuation);
        this.this$0 = vendedOrderDetailsViewModel;
        this.$orderId = str;
        this.$locationId = str2;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new VendedOrderDetailsViewModel$loadBarcode$2$result$1$2(this.this$0, this.$orderId, this.$locationId, continuation);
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
        VendedOrderDetailsViewModel vendedOrderDetailsViewModel = this.this$0;
        String str = this.$orderId;
        String str2 = this.$locationId;
        this.label = 1;
        Object objIssuePickupMaterialInternal = vendedOrderDetailsViewModel.issuePickupMaterialInternal(str, str2, this);
        return objIssuePickupMaterialInternal == coroutine_suspended ? coroutine_suspended : objIssuePickupMaterialInternal;
    }

    public final Object invoke(Continuation<? super FoodPodPickupMaterialResult> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
