package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemDetails;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class GeniePlusV2ReviewDetailViewModel$getOrderDetailsSuccessfulViewState$viewResult$2 extends FunctionReferenceImpl implements Function1<OrderItemDetails, Unit> {
    GeniePlusV2ReviewDetailViewModel$getOrderDetailsSuccessfulViewState$viewResult$2(Object obj) {
        super(1, obj, GeniePlusV2ReviewDetailViewModel.class, "onImportantDetailsClicked", "onImportantDetailsClicked(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OrderItemDetails) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OrderItemDetails orderItemDetails) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "p0");
        ((GeniePlusV2ReviewDetailViewModel) ((CallableReference) this).receiver).onImportantDetailsClicked(orderItemDetails);
    }
}
