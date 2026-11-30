package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0004klmnB\u0097\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0006\u0010!\u001a\u00020\u001c\u0012\b\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010%\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0&\u0012\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0014¢\u0006\u0004\b+\u0010,J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J\t\u0010Q\u001a\u00020\nHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010S\u001a\u00020\nHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010U\u001a\u00020\u0010HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010W\u001a\u00020\nHÆ\u0003J\u0011\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014HÆ\u0003J\u0017\u0010Y\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\t\u0010Z\u001a\u00020\u0018HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010\\\u001a\u00020\u001cHÆ\u0003J\t\u0010]\u001a\u00020\u001cHÆ\u0003J\t\u0010^\u001a\u00020\u001cHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010 HÆ\u0003J\t\u0010`\u001a\u00020\u001cHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010#HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010c\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0&HÆ\u0003J\u0011\u0010d\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0014HÆ\u0003JÁ\u0002\u0010e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\n2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u001c2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010%\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0&2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0014HÆ\u0001J\u0013\u0010f\u001a\u00020\u001c2\b\u0010g\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010h\u001a\u00020iHÖ\u0001J\t\u0010j\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010.R\u0011\u0010\u0012\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001f\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010CR\u0011\u0010\u001d\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bD\u0010CR\u0011\u0010\u001e\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010CR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bG\u0010CR\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010.R%\u0010%\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0&¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0019\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bM\u0010=¨\u0006o"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "", "ctaTitle", "", "ctaDeepLink", "onLLBundleBannerTapped", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "headerText", "headerIcon", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "imageAccessibility", "peekMenuTitle", "peekMenuOptions", "", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;", "onBundleRemoved", "displayState", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;", "bannerHeaderContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BannerHeaderContent;", "isDayOf", "", "withDivider", "isPurchase", RecommenderServiceConstants.DATE, "Ljava/util/Date;", "showTextCTA", "bundleDisplay", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleDisplay;", "productName", "analyticsTrackAction", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "modifiableOrders", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BannerHeaderContent;ZZZLjava/util/Date;ZLcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleDisplay;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/util/List;)V", "getCtaTitle", "()Ljava/lang/String;", "getCtaDeepLink", "getOnLLBundleBannerTapped", "()Lkotlin/jvm/functions/Function1;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getHeaderText", "getHeaderIcon", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "getImageAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getImageAccessibility", "getPeekMenuTitle", "getPeekMenuOptions", "()Ljava/util/List;", "getOnBundleRemoved", "getDisplayState", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;", "getBannerHeaderContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BannerHeaderContent;", "()Z", "getWithDivider", "getDate", "()Ljava/util/Date;", "getShowTextCTA", "getBundleDisplay", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleDisplay;", "getProductName", "getAnalyticsTrackAction", "()Lkotlin/jvm/functions/Function2;", "getModifiableOrders", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "other", "hashCode", "", "toString", "BundleDisplay", "BundleBannerStates", "BannerHeaderContent", "BundleBannerPeekMenuOption", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderLLBundleContent {
    public static final int $stable = 8;

    @NotNull
    private final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction;

    @Nullable
    private final BannerHeaderContent bannerHeaderContent;

    @Nullable
    private final BundleDisplay bundleDisplay;

    @Nullable
    private final String ctaDeepLink;

    @Nullable
    private final String ctaTitle;

    @Nullable
    private final Date date;

    @Nullable
    private final TextWithAccessibility description;

    @NotNull
    private final BundleBannerStates displayState;

    @Nullable
    private final MAImageAssetType.MAPeptasiaIcon headerIcon;

    @NotNull
    private final TextWithAccessibility headerText;

    @Nullable
    private final String imageAccessibility;

    @NotNull
    private final MAAssetType.MAImageAsset imageAsset;
    private final boolean isDayOf;
    private final boolean isPurchase;

    @Nullable
    private final List<OrderDetails> modifiableOrders;

    @NotNull
    private final Function1<String, Unit> onBundleRemoved;

    @Nullable
    private final Function1<Action.DeepLink, Unit> onLLBundleBannerTapped;

    @Nullable
    private final List<BundleBannerPeekMenuOption> peekMenuOptions;

    @NotNull
    private final TextWithAccessibility peekMenuTitle;

    @Nullable
    private final String productName;
    private final boolean showTextCTA;

    @NotNull
    private final TextWithAccessibility title;
    private final boolean withDivider;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BannerHeaderContent;", "", "headerTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "headerSubTitle", "headerImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;)V", "getHeaderTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeaderSubTitle", "getHeaderImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class BannerHeaderContent {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType.MAImageAsset headerImage;

        @Nullable
        private final TextWithAccessibility headerSubTitle;

        @NotNull
        private final TextWithAccessibility headerTitle;

        public BannerHeaderContent(@NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType.MAImageAsset mAImageAsset) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "headerTitle");
            Intrinsics.checkNotNullParameter(mAImageAsset, "headerImage");
            this.headerTitle = textWithAccessibility;
            this.headerSubTitle = textWithAccessibility2;
            this.headerImage = mAImageAsset;
        }

        public static /* synthetic */ BannerHeaderContent copy$default(BannerHeaderContent bannerHeaderContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType.MAImageAsset mAImageAsset, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = bannerHeaderContent.headerTitle;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = bannerHeaderContent.headerSubTitle;
            }
            if ((i & 4) != 0) {
                mAImageAsset = bannerHeaderContent.headerImage;
            }
            return bannerHeaderContent.copy(textWithAccessibility, textWithAccessibility2, mAImageAsset);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeaderTitle() {
            return this.headerTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getHeaderSubTitle() {
            return this.headerSubTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType.MAImageAsset getHeaderImage() {
            return this.headerImage;
        }

        @NotNull
        public final BannerHeaderContent copy(@NotNull TextWithAccessibility headerTitle, @Nullable TextWithAccessibility headerSubTitle, @NotNull MAAssetType.MAImageAsset headerImage) {
            Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
            Intrinsics.checkNotNullParameter(headerImage, "headerImage");
            return new BannerHeaderContent(headerTitle, headerSubTitle, headerImage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerHeaderContent)) {
                return false;
            }
            BannerHeaderContent bannerHeaderContent = (BannerHeaderContent) other;
            return Intrinsics.areEqual(this.headerTitle, bannerHeaderContent.headerTitle) && Intrinsics.areEqual(this.headerSubTitle, bannerHeaderContent.headerSubTitle) && Intrinsics.areEqual(this.headerImage, bannerHeaderContent.headerImage);
        }

        @NotNull
        public final MAAssetType.MAImageAsset getHeaderImage() {
            return this.headerImage;
        }

        @Nullable
        public final TextWithAccessibility getHeaderSubTitle() {
            return this.headerSubTitle;
        }

        @NotNull
        public final TextWithAccessibility getHeaderTitle() {
            return this.headerTitle;
        }

        public int hashCode() {
            int iHashCode = this.headerTitle.hashCode() * 31;
            TextWithAccessibility textWithAccessibility = this.headerSubTitle;
            return ((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.headerImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "BannerHeaderContent(headerTitle=" + this.headerTitle + ", headerSubTitle=" + this.headerSubTitle + ", headerImage=" + this.headerImage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;", "", "<init>", "(Ljava/lang/String;I)V", "FINISH_BOOKING_LL", "SELECTIONS_SECURED", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "LEARN_MORE", "PURCHASE_LL", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum BundleBannerStates {
        FINISH_BOOKING_LL,
        SELECTIONS_SECURED,
        BOOK_LL_NOW,
        BOOK_LL_AFTER_REDEEMING,
        LEARN_MORE,
        PURCHASE_LL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BundleBannerStates> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommenderLLBundleContent(@Nullable String str, @Nullable String str2, @Nullable Function1<? super Action.DeepLink, Unit> function1, @NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @Nullable MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, @NotNull MAAssetType.MAImageAsset mAImageAsset, @Nullable String str3, @NotNull TextWithAccessibility textWithAccessibility4, @Nullable List<BundleBannerPeekMenuOption> list, @NotNull Function1<? super String, Unit> function2, @NotNull BundleBannerStates bundleBannerStates, @Nullable BannerHeaderContent bannerHeaderContent, boolean z, boolean z2, boolean z3, @Nullable Date date, boolean z4, @Nullable BundleDisplay bundleDisplay, @Nullable String str4, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function3, @Nullable List<OrderDetails> list2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "headerText");
        Intrinsics.checkNotNullParameter(mAImageAsset, "imageAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "peekMenuTitle");
        Intrinsics.checkNotNullParameter(function2, "onBundleRemoved");
        Intrinsics.checkNotNullParameter(bundleBannerStates, "displayState");
        Intrinsics.checkNotNullParameter(function3, "analyticsTrackAction");
        this.ctaTitle = str;
        this.ctaDeepLink = str2;
        this.onLLBundleBannerTapped = function1;
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.headerText = textWithAccessibility3;
        this.headerIcon = mAPeptasiaIcon;
        this.imageAsset = mAImageAsset;
        this.imageAccessibility = str3;
        this.peekMenuTitle = textWithAccessibility4;
        this.peekMenuOptions = list;
        this.onBundleRemoved = function2;
        this.displayState = bundleBannerStates;
        this.bannerHeaderContent = bannerHeaderContent;
        this.isDayOf = z;
        this.withDivider = z2;
        this.isPurchase = z3;
        this.date = date;
        this.showTextCTA = z4;
        this.bundleDisplay = bundleDisplay;
        this.productName = str4;
        this.analyticsTrackAction = function3;
        this.modifiableOrders = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderLLBundleContent copy$default(RecommenderLLBundleContent recommenderLLBundleContent, String str, String str2, Function1 function1, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, MAAssetType.MAImageAsset mAImageAsset, String str3, TextWithAccessibility textWithAccessibility4, List list, Function1 function2, BundleBannerStates bundleBannerStates, BannerHeaderContent bannerHeaderContent, boolean z, boolean z2, boolean z3, Date date, boolean z4, BundleDisplay bundleDisplay, String str4, Function2 function3, List list2, int i, Object obj) {
        List list3;
        Function2 function4;
        String str5 = (i & 1) != 0 ? recommenderLLBundleContent.ctaTitle : str;
        String str6 = (i & 2) != 0 ? recommenderLLBundleContent.ctaDeepLink : str2;
        Function1 function5 = (i & 4) != 0 ? recommenderLLBundleContent.onLLBundleBannerTapped : function1;
        TextWithAccessibility textWithAccessibility5 = (i & 8) != 0 ? recommenderLLBundleContent.title : textWithAccessibility;
        TextWithAccessibility textWithAccessibility6 = (i & 16) != 0 ? recommenderLLBundleContent.description : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility7 = (i & 32) != 0 ? recommenderLLBundleContent.headerText : textWithAccessibility3;
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon2 = (i & 64) != 0 ? recommenderLLBundleContent.headerIcon : mAPeptasiaIcon;
        MAAssetType.MAImageAsset mAImageAsset2 = (i & 128) != 0 ? recommenderLLBundleContent.imageAsset : mAImageAsset;
        String str7 = (i & 256) != 0 ? recommenderLLBundleContent.imageAccessibility : str3;
        TextWithAccessibility textWithAccessibility8 = (i & 512) != 0 ? recommenderLLBundleContent.peekMenuTitle : textWithAccessibility4;
        List list4 = (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderLLBundleContent.peekMenuOptions : list;
        Function1 function6 = (i & 2048) != 0 ? recommenderLLBundleContent.onBundleRemoved : function2;
        BundleBannerStates bundleBannerStates2 = (i & 4096) != 0 ? recommenderLLBundleContent.displayState : bundleBannerStates;
        BannerHeaderContent bannerHeaderContent2 = (i & 8192) != 0 ? recommenderLLBundleContent.bannerHeaderContent : bannerHeaderContent;
        String str8 = str5;
        boolean z5 = (i & 16384) != 0 ? recommenderLLBundleContent.isDayOf : z;
        boolean z6 = (i & 32768) != 0 ? recommenderLLBundleContent.withDivider : z2;
        boolean z7 = (i & 65536) != 0 ? recommenderLLBundleContent.isPurchase : z3;
        Date date2 = (i & 131072) != 0 ? recommenderLLBundleContent.date : date;
        boolean z8 = (i & 262144) != 0 ? recommenderLLBundleContent.showTextCTA : z4;
        BundleDisplay bundleDisplay2 = (i & 524288) != 0 ? recommenderLLBundleContent.bundleDisplay : bundleDisplay;
        String str9 = (i & 1048576) != 0 ? recommenderLLBundleContent.productName : str4;
        Function2 function7 = (i & 2097152) != 0 ? recommenderLLBundleContent.analyticsTrackAction : function3;
        if ((i & 4194304) != 0) {
            function4 = function7;
            list3 = recommenderLLBundleContent.modifiableOrders;
        } else {
            list3 = list2;
            function4 = function7;
        }
        return recommenderLLBundleContent.copy(str8, str6, function5, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, mAPeptasiaIcon2, mAImageAsset2, str7, textWithAccessibility8, list4, function6, bundleBannerStates2, bannerHeaderContent2, z5, z6, z7, date2, z8, bundleDisplay2, str9, function4, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getPeekMenuTitle() {
        return this.peekMenuTitle;
    }

    @Nullable
    public final List<BundleBannerPeekMenuOption> component11() {
        return this.peekMenuOptions;
    }

    @NotNull
    public final Function1<String, Unit> component12() {
        return this.onBundleRemoved;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final BundleBannerStates getDisplayState() {
        return this.displayState;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final BannerHeaderContent getBannerHeaderContent() {
        return this.bannerHeaderContent;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsDayOf() {
        return this.isDayOf;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getWithDivider() {
        return this.withDivider;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsPurchase() {
        return this.isPurchase;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getShowTextCTA() {
        return this.showTextCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaDeepLink() {
        return this.ctaDeepLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final BundleDisplay getBundleDisplay() {
        return this.bundleDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    @NotNull
    public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> component22() {
        return this.analyticsTrackAction;
    }

    @Nullable
    public final List<OrderDetails> component23() {
        return this.modifiableOrders;
    }

    @Nullable
    public final Function1<Action.DeepLink, Unit> component3() {
        return this.onLLBundleBannerTapped;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MAImageAssetType.MAPeptasiaIcon getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MAAssetType.MAImageAsset getImageAsset() {
        return this.imageAsset;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @NotNull
    public final RecommenderLLBundleContent copy(@Nullable String ctaTitle, @Nullable String ctaDeepLink, @Nullable Function1<? super Action.DeepLink, Unit> onLLBundleBannerTapped, @NotNull TextWithAccessibility title, @Nullable TextWithAccessibility description, @NotNull TextWithAccessibility headerText, @Nullable MAImageAssetType.MAPeptasiaIcon headerIcon, @NotNull MAAssetType.MAImageAsset imageAsset, @Nullable String imageAccessibility, @NotNull TextWithAccessibility peekMenuTitle, @Nullable List<BundleBannerPeekMenuOption> peekMenuOptions, @NotNull Function1<? super String, Unit> onBundleRemoved, @NotNull BundleBannerStates displayState, @Nullable BannerHeaderContent bannerHeaderContent, boolean isDayOf, boolean withDivider, boolean isPurchase, @Nullable Date date, boolean showTextCTA, @Nullable BundleDisplay bundleDisplay, @Nullable String productName, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, @Nullable List<OrderDetails> modifiableOrders) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
        Intrinsics.checkNotNullParameter(peekMenuTitle, "peekMenuTitle");
        Intrinsics.checkNotNullParameter(onBundleRemoved, "onBundleRemoved");
        Intrinsics.checkNotNullParameter(displayState, "displayState");
        Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
        return new RecommenderLLBundleContent(ctaTitle, ctaDeepLink, onLLBundleBannerTapped, title, description, headerText, headerIcon, imageAsset, imageAccessibility, peekMenuTitle, peekMenuOptions, onBundleRemoved, displayState, bannerHeaderContent, isDayOf, withDivider, isPurchase, date, showTextCTA, bundleDisplay, productName, analyticsTrackAction, modifiableOrders);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderLLBundleContent)) {
            return false;
        }
        RecommenderLLBundleContent recommenderLLBundleContent = (RecommenderLLBundleContent) other;
        return Intrinsics.areEqual(this.ctaTitle, recommenderLLBundleContent.ctaTitle) && Intrinsics.areEqual(this.ctaDeepLink, recommenderLLBundleContent.ctaDeepLink) && Intrinsics.areEqual(this.onLLBundleBannerTapped, recommenderLLBundleContent.onLLBundleBannerTapped) && Intrinsics.areEqual(this.title, recommenderLLBundleContent.title) && Intrinsics.areEqual(this.description, recommenderLLBundleContent.description) && Intrinsics.areEqual(this.headerText, recommenderLLBundleContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderLLBundleContent.headerIcon) && Intrinsics.areEqual(this.imageAsset, recommenderLLBundleContent.imageAsset) && Intrinsics.areEqual(this.imageAccessibility, recommenderLLBundleContent.imageAccessibility) && Intrinsics.areEqual(this.peekMenuTitle, recommenderLLBundleContent.peekMenuTitle) && Intrinsics.areEqual(this.peekMenuOptions, recommenderLLBundleContent.peekMenuOptions) && Intrinsics.areEqual(this.onBundleRemoved, recommenderLLBundleContent.onBundleRemoved) && this.displayState == recommenderLLBundleContent.displayState && Intrinsics.areEqual(this.bannerHeaderContent, recommenderLLBundleContent.bannerHeaderContent) && this.isDayOf == recommenderLLBundleContent.isDayOf && this.withDivider == recommenderLLBundleContent.withDivider && this.isPurchase == recommenderLLBundleContent.isPurchase && Intrinsics.areEqual(this.date, recommenderLLBundleContent.date) && this.showTextCTA == recommenderLLBundleContent.showTextCTA && Intrinsics.areEqual(this.bundleDisplay, recommenderLLBundleContent.bundleDisplay) && Intrinsics.areEqual(this.productName, recommenderLLBundleContent.productName) && Intrinsics.areEqual(this.analyticsTrackAction, recommenderLLBundleContent.analyticsTrackAction) && Intrinsics.areEqual(this.modifiableOrders, recommenderLLBundleContent.modifiableOrders);
    }

    @NotNull
    public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getAnalyticsTrackAction() {
        return this.analyticsTrackAction;
    }

    @Nullable
    public final BannerHeaderContent getBannerHeaderContent() {
        return this.bannerHeaderContent;
    }

    @Nullable
    public final BundleDisplay getBundleDisplay() {
        return this.bundleDisplay;
    }

    @Nullable
    public final String getCtaDeepLink() {
        return this.ctaDeepLink;
    }

    @Nullable
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @Nullable
    public final Date getDate() {
        return this.date;
    }

    @Nullable
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final BundleBannerStates getDisplayState() {
        return this.displayState;
    }

    @Nullable
    public final MAImageAssetType.MAPeptasiaIcon getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @Nullable
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @NotNull
    public final MAAssetType.MAImageAsset getImageAsset() {
        return this.imageAsset;
    }

    @Nullable
    public final List<OrderDetails> getModifiableOrders() {
        return this.modifiableOrders;
    }

    @NotNull
    public final Function1<String, Unit> getOnBundleRemoved() {
        return this.onBundleRemoved;
    }

    @Nullable
    public final Function1<Action.DeepLink, Unit> getOnLLBundleBannerTapped() {
        return this.onLLBundleBannerTapped;
    }

    @Nullable
    public final List<BundleBannerPeekMenuOption> getPeekMenuOptions() {
        return this.peekMenuOptions;
    }

    @NotNull
    public final TextWithAccessibility getPeekMenuTitle() {
        return this.peekMenuTitle;
    }

    @Nullable
    public final String getProductName() {
        return this.productName;
    }

    public final boolean getShowTextCTA() {
        return this.showTextCTA;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public final boolean getWithDivider() {
        return this.withDivider;
    }

    public int hashCode() {
        String str = this.ctaTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaDeepLink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Function1<Action.DeepLink, Unit> function1 = this.onLLBundleBannerTapped;
        int iHashCode3 = (((iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31) + this.title.hashCode()) * 31;
        TextWithAccessibility textWithAccessibility = this.description;
        int iHashCode4 = (((iHashCode3 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.headerText.hashCode()) * 31;
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = this.headerIcon;
        int iHashCode5 = (((iHashCode4 + (mAPeptasiaIcon == null ? 0 : mAPeptasiaIcon.hashCode())) * 31) + this.imageAsset.hashCode()) * 31;
        String str3 = this.imageAccessibility;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.peekMenuTitle.hashCode()) * 31;
        List<BundleBannerPeekMenuOption> list = this.peekMenuOptions;
        int iHashCode7 = (((((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + this.onBundleRemoved.hashCode()) * 31) + this.displayState.hashCode()) * 31;
        BannerHeaderContent bannerHeaderContent = this.bannerHeaderContent;
        int iHashCode8 = (((((((iHashCode7 + (bannerHeaderContent == null ? 0 : bannerHeaderContent.hashCode())) * 31) + Boolean.hashCode(this.isDayOf)) * 31) + Boolean.hashCode(this.withDivider)) * 31) + Boolean.hashCode(this.isPurchase)) * 31;
        Date date = this.date;
        int iHashCode9 = (((iHashCode8 + (date == null ? 0 : date.hashCode())) * 31) + Boolean.hashCode(this.showTextCTA)) * 31;
        BundleDisplay bundleDisplay = this.bundleDisplay;
        int iHashCode10 = (iHashCode9 + (bundleDisplay == null ? 0 : bundleDisplay.hashCode())) * 31;
        String str4 = this.productName;
        int iHashCode11 = (((iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.analyticsTrackAction.hashCode()) * 31;
        List<OrderDetails> list2 = this.modifiableOrders;
        return iHashCode11 + (list2 != null ? list2.hashCode() : 0);
    }

    public final boolean isDayOf() {
        return this.isDayOf;
    }

    public final boolean isPurchase() {
        return this.isPurchase;
    }

    @NotNull
    public String toString() {
        return "RecommenderLLBundleContent(ctaTitle=" + this.ctaTitle + ", ctaDeepLink=" + this.ctaDeepLink + ", onLLBundleBannerTapped=" + this.onLLBundleBannerTapped + ", title=" + this.title + ", description=" + this.description + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", imageAsset=" + this.imageAsset + ", imageAccessibility=" + this.imageAccessibility + ", peekMenuTitle=" + this.peekMenuTitle + ", peekMenuOptions=" + this.peekMenuOptions + ", onBundleRemoved=" + this.onBundleRemoved + ", displayState=" + this.displayState + ", bannerHeaderContent=" + this.bannerHeaderContent + ", isDayOf=" + this.isDayOf + ", withDivider=" + this.withDivider + ", isPurchase=" + this.isPurchase + ", date=" + this.date + ", showTextCTA=" + this.showTextCTA + ", bundleDisplay=" + this.bundleDisplay + ", productName=" + this.productName + ", analyticsTrackAction=" + this.analyticsTrackAction + ", modifiableOrders=" + this.modifiableOrders + ")";
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleDisplay;", "", "modifiable", "", "productContentId", "", "ellipsesMenuButtonAccessibilityLabel", "parkName", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModifiable", "()Z", "getProductContentId", "()Ljava/lang/String;", "getEllipsesMenuButtonAccessibilityLabel", "getParkName", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class BundleDisplay {
        public static final int $stable = 0;

        @NotNull
        private final String ellipsesMenuButtonAccessibilityLabel;
        private final boolean modifiable;

        @Nullable
        private final String parkName;

        @Nullable
        private final String productContentId;

        public BundleDisplay(boolean z, @Nullable String str, @NotNull String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str2, "ellipsesMenuButtonAccessibilityLabel");
            this.modifiable = z;
            this.productContentId = str;
            this.ellipsesMenuButtonAccessibilityLabel = str2;
            this.parkName = str3;
        }

        public static /* synthetic */ BundleDisplay copy$default(BundleDisplay bundleDisplay, boolean z, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = bundleDisplay.modifiable;
            }
            if ((i & 2) != 0) {
                str = bundleDisplay.productContentId;
            }
            if ((i & 4) != 0) {
                str2 = bundleDisplay.ellipsesMenuButtonAccessibilityLabel;
            }
            if ((i & 8) != 0) {
                str3 = bundleDisplay.parkName;
            }
            return bundleDisplay.copy(z, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getModifiable() {
            return this.modifiable;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEllipsesMenuButtonAccessibilityLabel() {
            return this.ellipsesMenuButtonAccessibilityLabel;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final BundleDisplay copy(boolean modifiable, @Nullable String productContentId, @NotNull String ellipsesMenuButtonAccessibilityLabel, @Nullable String parkName) {
            Intrinsics.checkNotNullParameter(ellipsesMenuButtonAccessibilityLabel, "ellipsesMenuButtonAccessibilityLabel");
            return new BundleDisplay(modifiable, productContentId, ellipsesMenuButtonAccessibilityLabel, parkName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleDisplay)) {
                return false;
            }
            BundleDisplay bundleDisplay = (BundleDisplay) other;
            return this.modifiable == bundleDisplay.modifiable && Intrinsics.areEqual(this.productContentId, bundleDisplay.productContentId) && Intrinsics.areEqual(this.ellipsesMenuButtonAccessibilityLabel, bundleDisplay.ellipsesMenuButtonAccessibilityLabel) && Intrinsics.areEqual(this.parkName, bundleDisplay.parkName);
        }

        @NotNull
        public final String getEllipsesMenuButtonAccessibilityLabel() {
            return this.ellipsesMenuButtonAccessibilityLabel;
        }

        public final boolean getModifiable() {
            return this.modifiable;
        }

        @Nullable
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        public final String getProductContentId() {
            return this.productContentId;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.modifiable) * 31;
            String str = this.productContentId;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ellipsesMenuButtonAccessibilityLabel.hashCode()) * 31;
            String str2 = this.parkName;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BundleDisplay(modifiable=" + this.modifiable + ", productContentId=" + this.productContentId + ", ellipsesMenuButtonAccessibilityLabel=" + this.ellipsesMenuButtonAccessibilityLabel + ", parkName=" + this.parkName + ")";
        }

        public /* synthetic */ BundleDisplay(boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, str, str2, (i & 8) != 0 ? null : str3);
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u0017\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011HÆ\u0003J}\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011HÆ\u0001J\u0013\u0010/\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00064"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;", "", "type", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "headerIcon", "", "ctaDeepLink", "ctaTitle", "showCTA", "", "guestAvatars", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "onClick", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "", "<init>", "(Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLjava/util/List;Lkotlin/jvm/functions/Function1;)V", "getType", "()Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getHeaderIcon", "()Ljava/lang/String;", "getCtaDeepLink", "getCtaTitle", "getShowCTA", "()Z", "getGuestAvatars", "()Ljava/util/List;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class BundleBannerPeekMenuOption {
        public static final int $stable = 8;

        @Nullable
        private final String ctaDeepLink;

        @Nullable
        private final TextWithAccessibility ctaTitle;

        @Nullable
        private final TextWithAccessibility description;

        @NotNull
        private final List<MAAssetType> guestAvatars;

        @NotNull
        private final String headerIcon;

        @Nullable
        private final Function1<Action.DeepLink, Unit> onClick;
        private final boolean showCTA;

        @NotNull
        private final TextWithAccessibility title;

        @NotNull
        private final SubMenuType type;

        public BundleBannerPeekMenuOption(@NotNull SubMenuType subMenuType, @NotNull TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @NotNull String str, @Nullable String str2, @Nullable TextWithAccessibility textWithAccessibility3, boolean z, @NotNull List<? extends MAAssetType> list, @Nullable Function1<? super Action.DeepLink, Unit> function1) {
            Intrinsics.checkNotNullParameter(subMenuType, "type");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(str, "headerIcon");
            Intrinsics.checkNotNullParameter(list, "guestAvatars");
            this.type = subMenuType;
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.headerIcon = str;
            this.ctaDeepLink = str2;
            this.ctaTitle = textWithAccessibility3;
            this.showCTA = z;
            this.guestAvatars = list;
            this.onClick = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BundleBannerPeekMenuOption copy$default(BundleBannerPeekMenuOption bundleBannerPeekMenuOption, SubMenuType subMenuType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, String str2, TextWithAccessibility textWithAccessibility3, boolean z, List list, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                subMenuType = bundleBannerPeekMenuOption.type;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = bundleBannerPeekMenuOption.title;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = bundleBannerPeekMenuOption.description;
            }
            if ((i & 8) != 0) {
                str = bundleBannerPeekMenuOption.headerIcon;
            }
            if ((i & 16) != 0) {
                str2 = bundleBannerPeekMenuOption.ctaDeepLink;
            }
            if ((i & 32) != 0) {
                textWithAccessibility3 = bundleBannerPeekMenuOption.ctaTitle;
            }
            if ((i & 64) != 0) {
                z = bundleBannerPeekMenuOption.showCTA;
            }
            if ((i & 128) != 0) {
                list = bundleBannerPeekMenuOption.guestAvatars;
            }
            if ((i & 256) != 0) {
                function1 = bundleBannerPeekMenuOption.onClick;
            }
            List list2 = list;
            Function1 function2 = function1;
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            boolean z2 = z;
            String str3 = str2;
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility2;
            return bundleBannerPeekMenuOption.copy(subMenuType, textWithAccessibility, textWithAccessibility5, str, str3, textWithAccessibility4, z2, list2, function2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SubMenuType getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getHeaderIcon() {
            return this.headerIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCtaDeepLink() {
            return this.ctaDeepLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getShowCTA() {
            return this.showCTA;
        }

        @NotNull
        public final List<MAAssetType> component8() {
            return this.guestAvatars;
        }

        @Nullable
        public final Function1<Action.DeepLink, Unit> component9() {
            return this.onClick;
        }

        @NotNull
        public final BundleBannerPeekMenuOption copy(@NotNull SubMenuType type, @NotNull TextWithAccessibility title, @Nullable TextWithAccessibility description, @NotNull String headerIcon, @Nullable String ctaDeepLink, @Nullable TextWithAccessibility ctaTitle, boolean showCTA, @NotNull List<? extends MAAssetType> guestAvatars, @Nullable Function1<? super Action.DeepLink, Unit> onClick) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
            Intrinsics.checkNotNullParameter(guestAvatars, "guestAvatars");
            return new BundleBannerPeekMenuOption(type, title, description, headerIcon, ctaDeepLink, ctaTitle, showCTA, guestAvatars, onClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BundleBannerPeekMenuOption)) {
                return false;
            }
            BundleBannerPeekMenuOption bundleBannerPeekMenuOption = (BundleBannerPeekMenuOption) other;
            return this.type == bundleBannerPeekMenuOption.type && Intrinsics.areEqual(this.title, bundleBannerPeekMenuOption.title) && Intrinsics.areEqual(this.description, bundleBannerPeekMenuOption.description) && Intrinsics.areEqual(this.headerIcon, bundleBannerPeekMenuOption.headerIcon) && Intrinsics.areEqual(this.ctaDeepLink, bundleBannerPeekMenuOption.ctaDeepLink) && Intrinsics.areEqual(this.ctaTitle, bundleBannerPeekMenuOption.ctaTitle) && this.showCTA == bundleBannerPeekMenuOption.showCTA && Intrinsics.areEqual(this.guestAvatars, bundleBannerPeekMenuOption.guestAvatars) && Intrinsics.areEqual(this.onClick, bundleBannerPeekMenuOption.onClick);
        }

        @Nullable
        public final String getCtaDeepLink() {
            return this.ctaDeepLink;
        }

        @Nullable
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
        }

        @Nullable
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final List<MAAssetType> getGuestAvatars() {
            return this.guestAvatars;
        }

        @NotNull
        public final String getHeaderIcon() {
            return this.headerIcon;
        }

        @Nullable
        public final Function1<Action.DeepLink, Unit> getOnClick() {
            return this.onClick;
        }

        public final boolean getShowCTA() {
            return this.showCTA;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final SubMenuType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = ((this.type.hashCode() * 31) + this.title.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.description;
            int iHashCode2 = (((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.headerIcon.hashCode()) * 31;
            String str = this.ctaDeepLink;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility2 = this.ctaTitle;
            int iHashCode4 = (((((iHashCode3 + (textWithAccessibility2 == null ? 0 : textWithAccessibility2.hashCode())) * 31) + Boolean.hashCode(this.showCTA)) * 31) + this.guestAvatars.hashCode()) * 31;
            Function1<Action.DeepLink, Unit> function1 = this.onClick;
            return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BundleBannerPeekMenuOption(type=" + this.type + ", title=" + this.title + ", description=" + this.description + ", headerIcon=" + this.headerIcon + ", ctaDeepLink=" + this.ctaDeepLink + ", ctaTitle=" + this.ctaTitle + ", showCTA=" + this.showCTA + ", guestAvatars=" + this.guestAvatars + ", onClick=" + this.onClick + ")";
        }

        public /* synthetic */ BundleBannerPeekMenuOption(SubMenuType subMenuType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, String str2, TextWithAccessibility textWithAccessibility3, boolean z, List list, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(subMenuType, textWithAccessibility, (i & 4) != 0 ? null : textWithAccessibility2, str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : textWithAccessibility3, (i & 64) != 0 ? false : z, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? null : function1);
        }
    }

    public /* synthetic */ RecommenderLLBundleContent(String str, String str2, Function1 function1, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, MAAssetType.MAImageAsset mAImageAsset, String str3, TextWithAccessibility textWithAccessibility4, List list, Function1 function2, BundleBannerStates bundleBannerStates, BannerHeaderContent bannerHeaderContent, boolean z, boolean z2, boolean z3, Date date, boolean z4, BundleDisplay bundleDisplay, String str4, Function2 function3, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, function1, textWithAccessibility, textWithAccessibility2, textWithAccessibility3, mAPeptasiaIcon, mAImageAsset, (i & 256) != 0 ? null : str3, textWithAccessibility4, list, function2, bundleBannerStates, (i & 8192) != 0 ? null : bannerHeaderContent, z, z2, z3, (i & 131072) != 0 ? null : date, z4, bundleDisplay, str4, function3, list2);
    }
}
