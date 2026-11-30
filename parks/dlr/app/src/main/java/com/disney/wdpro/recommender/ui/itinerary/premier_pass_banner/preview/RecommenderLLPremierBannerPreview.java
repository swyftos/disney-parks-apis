package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.preview;

import android.annotation.SuppressLint;
import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/preview/RecommenderLLPremierBannerPreview;", "Lw3/a;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "<init>", "()V", "getUIRecommenderItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "destination", "", "mockLLPremierBannerAction", "(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SuppressLint({"VisibleForTests"})
public final class RecommenderLLPremierBannerPreview implements w3.a<UIRecommenderItem> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<UIRecommenderItem> values = SequencesKt.sequenceOf(getUIRecommenderItem());

    private final UIRecommenderItem getUIRecommenderItem() {
        UIRecommenderItem.Builder builder = new UIRecommenderItem.Builder();
        builder.id("");
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.mdx_default_avatar, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        i0.a aVar = i0.b;
        RecommenderPremierPassBannerContent recommenderPremierPassBannerContent = new RecommenderPremierPassBannerContent("", mAImageAsset, CollectionsKt.listOf(new i0[]{i0.m(aVar.k()), i0.m(aVar.k())}), new TextWithAccessibility("Lightning Lane Premier Pass", (String) null, 2, (DefaultConstructorMarker) null), new MAImageAssetType.MAPeptasiaIcon("\ue55b", 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), new TextWithAccessibility("Magic Kingdom Lightning Lane Premier Pass", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid", (String) null, 2, (DefaultConstructorMarker) null), "Today, Sep 17, 2023", "Redeem", new Action.DeepLink("", (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), "See Experiences", new Action.DeepLink("", (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), new RecommenderLLPremierBannerPreview$getUIRecommenderItem$1$premierBannerContent$1(this), new TextWithAccessibility("Lightning Lane Premier Pass", (String) null, 2, (DefaultConstructorMarker) null), new Date(), new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.mdx_default_avatar, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), CollectionsKt.emptyList(), false, new RecommenderPremierPassBannerContent.PremierPassDisplay(false, "", "", "MAGIC_KINGDOM"), new Function2() { // from class: com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.preview.a
            public final Object invoke(Object obj, Object obj2) {
                return RecommenderLLPremierBannerPreview.getUIRecommenderItem$lambda$0$0((RecommenderTrackingContent) obj, (RecommenderAnalyticsCardClickTypeInfo) obj2);
            }
        }, null, CollectionsKt.emptyList());
        builder.primaryCTA("Redeem", new Action.DeepLink("", (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null));
        UIRecommenderItem.Builder.secondaryCTA$default(builder, "See experiences", (DeepLinkNavigationEntry) null, 2, (Object) null);
        builder.startDate(new Date());
        builder.activityType("Lightning Lane Premier Bundle");
        builder.name("Magic Kingdom Lightning Lane Premier Pass");
        builder.premierBannerUIContent(recommenderPremierPassBannerContent);
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUIRecommenderItem$lambda$0$0(RecommenderTrackingContent recommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo) {
        Intrinsics.checkNotNullParameter(recommenderAnalyticsCardClickTypeInfo, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mockLLPremierBannerAction(Action.DeepLink destination) {
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<UIRecommenderItem> getValues() {
        return this.values;
    }
}
