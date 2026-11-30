package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.preview;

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
final /* synthetic */ class RecommenderLLPremierBannerPreview$getUIRecommenderItem$1$premierBannerContent$1 extends FunctionReferenceImpl implements Function1<Action.DeepLink, Unit> {
    RecommenderLLPremierBannerPreview$getUIRecommenderItem$1$premierBannerContent$1(Object obj) {
        super(1, obj, RecommenderLLPremierBannerPreview.class, "mockLLPremierBannerAction", "mockLLPremierBannerAction(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Action.DeepLink) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Action.DeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "p0");
        ((RecommenderLLPremierBannerPreview) ((CallableReference) this).receiver).mockLLPremierBannerAction(deepLink);
    }
}
