package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
final /* synthetic */ class RecommenderMyDayViewModel$getItinerary$1$1$9 extends FunctionReferenceImpl implements Function1<Action.DeepLink, Unit> {
    RecommenderMyDayViewModel$getItinerary$1$1$9(Object obj) {
        super(1, obj, RecommenderMyDayViewModel.class, "onPremierBannerTap", "onPremierBannerTap(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Action.DeepLink) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Action.DeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "p0");
        ((RecommenderMyDayViewModel) ((CallableReference) this).receiver).onPremierBannerTap(deepLink);
    }
}
