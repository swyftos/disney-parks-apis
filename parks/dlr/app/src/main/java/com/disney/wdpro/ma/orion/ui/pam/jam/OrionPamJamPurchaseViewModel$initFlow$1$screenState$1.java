package com.disney.wdpro.ma.orion.ui.pam.jam;

import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionPamJamPurchaseViewModel$initFlow$1$screenState$1 extends FunctionReferenceImpl implements Function1<OrderDetails, Unit> {
    OrionPamJamPurchaseViewModel$initFlow$1$screenState$1(Object obj) {
        super(1, obj, OrionPamJamPurchaseViewModel.class, "onModifyGuestHandlerClicked", "onModifyGuestHandlerClicked(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
        invoke((OrderDetails) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(OrderDetails orderDetails) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderDetails, "p0");
        ((OrionPamJamPurchaseViewModel) ((CallableReference) this).receiver).onModifyGuestHandlerClicked(orderDetails);
    }
}
