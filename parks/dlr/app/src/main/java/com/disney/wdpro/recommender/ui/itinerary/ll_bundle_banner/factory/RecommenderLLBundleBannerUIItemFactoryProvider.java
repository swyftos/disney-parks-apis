package com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleBannerUIItemFactoryProvider;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "banner", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;", "trackingContent", "Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleUIItemFactory;", "provide", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;)Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleUIItemFactory;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderLLBundleBannerUIItemFactoryProvider {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @Inject
    public RecommenderLLBundleBannerUIItemFactoryProvider(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @NotNull
    public final RecommenderLLBundleUIItemFactory provide(@NotNull RecommenderLLBundleContent banner, @NotNull RecommenderTrackingContent.BundleBannerTrackingContent trackingContent) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(trackingContent, "trackingContent");
        return new RecommenderLLBundleBannerUIItemFactory(banner, this.crashHelper, trackingContent);
    }
}
