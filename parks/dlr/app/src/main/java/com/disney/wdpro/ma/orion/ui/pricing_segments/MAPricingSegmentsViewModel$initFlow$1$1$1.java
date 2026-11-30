package com.disney.wdpro.ma.orion.ui.pricing_segments;

import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.OrionGeniePlusPurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.pricing_segments.navigation.MAPricingSegmentsNavOutputs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MAPricingSegmentsViewModel$initFlow$1$1$1 extends FunctionReferenceImpl implements Function1<OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction, Unit> {
    MAPricingSegmentsViewModel$initFlow$1$1$1(Object obj) {
        super(1, obj, MAPricingSegmentsNavOutputs.class, "onPurchaseClicked", "onPurchaseClicked(Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PricingSegmentSelectedAction;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction pricingSegmentSelectedAction) {
        Intrinsics.checkNotNullParameter(pricingSegmentSelectedAction, "p0");
        ((MAPricingSegmentsNavOutputs) ((CallableReference) this).receiver).onPurchaseClicked(pricingSegmentSelectedAction);
    }
}
