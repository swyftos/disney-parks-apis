package com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.factory;

import android.annotation.SuppressLint;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleBannerUIItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/ll_bundle_banner/factory/RecommenderLLBundleUIItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "bundleBanner", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;", "trackingContent", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;)V", "", "ctaDeepLink", RecommenderServiceConstants.PARK_ID, "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "createCTA", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "createUIItemBanner", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderLLBundleBannerUIItemFactory implements RecommenderLLBundleUIItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderLLBundleContent bundleBanner;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderTrackingContent.BundleBannerTrackingContent trackingContent;

    public RecommenderLLBundleBannerUIItemFactory(@NotNull RecommenderLLBundleContent recommenderLLBundleContent, @NotNull o oVar, @NotNull RecommenderTrackingContent.BundleBannerTrackingContent bundleBannerTrackingContent) {
        Intrinsics.checkNotNullParameter(recommenderLLBundleContent, "bundleBanner");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bundleBannerTrackingContent, "trackingContent");
        this.bundleBanner = recommenderLLBundleContent;
        this.crashHelper = oVar;
        this.trackingContent = bundleBannerTrackingContent;
    }

    private final Action.DeepLink createCTA(String ctaDeepLink, String parkId) {
        if (StringsKt.contains$default(ctaDeepLink, RecommenderServiceConstants.PARK_ID, false, 2, (Object) null) && parkId != null) {
            ctaDeepLink = StringUtils.getThemedString(ctaDeepLink, MapsKt.mapOf(TuplesKt.to(RecommenderServiceConstants.PARK_ID, parkId)), this.crashHelper, "{", "}");
        }
        return new Action.DeepLink(ctaDeepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.factory.RecommenderLLBundleUIItemFactory
    @SuppressLint({"VisibleForTests"})
    @NotNull
    public UIRecommenderItem createUIItemBanner() {
        UIRecommenderItem.Builder builder = new UIRecommenderItem.Builder();
        RecommenderLLBundleContent recommenderLLBundleContent = this.bundleBanner;
        ItineraryItem.ItemType itemType = ItineraryItem.ItemType.BUNDLE_BANNER;
        builder.id(itemType.getValue());
        builder.activityType(recommenderLLBundleContent.getHeaderText().getText());
        builder.name(recommenderLLBundleContent.getTitle().getText());
        builder.withThumbnail(recommenderLLBundleContent.getImageAsset());
        TextWithAccessibility description = recommenderLLBundleContent.getDescription();
        builder.statusDescription(description != null ? description.getText() : null);
        if (!recommenderLLBundleContent.isPurchase()) {
            builder.startDate(recommenderLLBundleContent.getDate());
        }
        builder.itemType(itemType.getValue());
        RecommenderLLBundleContent.BundleDisplay bundleDisplay = recommenderLLBundleContent.getBundleDisplay();
        builder.ellipsesMenuButtonAccessibilityLabel(bundleDisplay != null ? bundleDisplay.getEllipsesMenuButtonAccessibilityLabel() : null);
        builder.bundleBannerContent(recommenderLLBundleContent);
        builder.setCardTrackingContent(this.trackingContent);
        builder.setAnalyticsTracker(recommenderLLBundleContent.getAnalyticsTrackAction());
        if (recommenderLLBundleContent.getCtaDeepLink() != null) {
            RecommenderLLBundleContent.BundleDisplay bundleDisplay2 = recommenderLLBundleContent.getBundleDisplay();
            builder.primaryCTA(recommenderLLBundleContent.getCtaTitle(), createCTA(recommenderLLBundleContent.getCtaDeepLink(), bundleDisplay2 != null ? bundleDisplay2.getProductContentId() : null));
        }
        return builder.build();
    }
}
