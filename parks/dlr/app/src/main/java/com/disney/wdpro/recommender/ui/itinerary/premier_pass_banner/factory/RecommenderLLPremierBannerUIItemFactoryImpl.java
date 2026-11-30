package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory;

import android.annotation.SuppressLint;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderLLPremierBannerUIItemFactoryImpl;", "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/factory/RecommenderLLPremierBannerUIItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "premierBannerContent", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;", "trackingContent", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "createUIItem", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$PremierBannerTrackingContent;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderLLPremierBannerUIItemFactoryImpl implements RecommenderLLPremierBannerUIItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderPremierPassBannerContent premierBannerContent;

    @NotNull
    private final RecommenderTrackingContent.PremierBannerTrackingContent trackingContent;

    @Inject
    public RecommenderLLPremierBannerUIItemFactoryImpl(@NotNull RecommenderPremierPassBannerContent recommenderPremierPassBannerContent, @NotNull o oVar, @NotNull RecommenderTrackingContent.PremierBannerTrackingContent premierBannerTrackingContent) {
        Intrinsics.checkNotNullParameter(recommenderPremierPassBannerContent, "premierBannerContent");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(premierBannerTrackingContent, "trackingContent");
        this.premierBannerContent = recommenderPremierPassBannerContent;
        this.crashHelper = oVar;
        this.trackingContent = premierBannerTrackingContent;
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory.RecommenderLLPremierBannerUIItemFactory
    @SuppressLint({"VisibleForTests"})
    @NotNull
    public MADiffUtilAdapterItem createUIItem() {
        UIRecommenderItem.Builder builder = new UIRecommenderItem.Builder();
        RecommenderPremierPassBannerContent recommenderPremierPassBannerContent = this.premierBannerContent;
        ItineraryItem.ItemType itemType = ItineraryItem.ItemType.PREMIER_PASS_BANNER;
        builder.id(itemType.getValue());
        builder.activityType(recommenderPremierPassBannerContent.getHeaderText().getText());
        builder.name(recommenderPremierPassBannerContent.getTitle().getText());
        builder.withThumbnail(recommenderPremierPassBannerContent.getImageAsset());
        builder.itemType(itemType.getValue());
        builder.startDate(recommenderPremierPassBannerContent.getStartDate());
        RecommenderPremierPassBannerContent.PremierPassDisplay premierPassDisplay = recommenderPremierPassBannerContent.getPremierPassDisplay();
        builder.ellipsesMenuButtonAccessibilityLabel(premierPassDisplay != null ? premierPassDisplay.getEllipsesMenuButtonAccessibilityLabel() : null);
        builder.setCardTrackingContent(this.trackingContent);
        builder.premierBannerUIContent(recommenderPremierPassBannerContent);
        builder.setAnalyticsTracker(recommenderPremierPassBannerContent.getAnalyticsTrackAction());
        return new RecommenderPremierPassBannerAdapter.ViewType(builder.build());
    }
}
