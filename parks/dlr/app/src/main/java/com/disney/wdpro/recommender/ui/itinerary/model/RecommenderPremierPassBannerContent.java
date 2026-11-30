package com.disney.wdpro.recommender.ui.itinerary.model;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001:\u0002yzB\u008c\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0015\u0012\u0006\u0010\u001b\u001a\u00020\t\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\u001a\u0010(\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00190%\u0012\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u0006\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0006¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b9\u00106J\u0010\u0010:\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b:\u00106J\u0010\u0010;\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b;\u00100J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u00100J\u0010\u0010=\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u00100J\u0012\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b@\u0010>J+\u0010A\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0015HÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\tHÆ\u0003¢\u0006\u0004\bC\u00106J\u0010\u0010D\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\bF\u00102J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006HÆ\u0003¢\u0006\u0004\bG\u00104J\u0010\u0010H\u001a\u00020!HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bJ\u0010KJ$\u0010L\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00190%HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bN\u00104J\u0016\u0010O\u001a\b\u0012\u0004\u0012\u00020+0\u0006HÆ\u0003¢\u0006\u0004\bO\u00104JÁ\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00112#\b\u0002\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u00152\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00042\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00062\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u001c\b\u0002\u0010(\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00190%2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00062\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0006HÆ\u0001¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bR\u00100J\u0010\u0010T\u001a\u00020SHÖ\u0001¢\u0006\u0004\bT\u0010UJ\u001a\u0010W\u001a\u00020!2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bW\u0010XR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010Y\u001a\u0004\bZ\u00100R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010[\u001a\u0004\b\\\u00102R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010]\u001a\u0004\b^\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010_\u001a\u0004\b`\u00106R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010a\u001a\u0004\bb\u00108R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010_\u001a\u0004\bc\u00106R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010_\u001a\u0004\bd\u00106R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010Y\u001a\u0004\be\u00100R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010Y\u001a\u0004\bf\u00100R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010g\u001a\u0004\bh\u0010>R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010Y\u001a\u0004\bi\u00100R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010g\u001a\u0004\bj\u0010>R2\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010k\u001a\u0004\bl\u0010BR\u0017\u0010\u001b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010_\u001a\u0004\bm\u00106R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010n\u001a\u0004\bo\u0010ER\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010[\u001a\u0004\bp\u00102R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00068\u0006¢\u0006\f\n\u0004\b \u0010]\u001a\u0004\bq\u00104R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010r\u001a\u0004\b\"\u0010IR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010s\u001a\u0004\bt\u0010KR+\u0010(\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00190%8\u0006¢\u0006\f\n\u0004\b(\u0010u\u001a\u0004\bv\u0010MR\u001f\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010]\u001a\u0004\bw\u00104R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00068\u0006¢\u0006\f\n\u0004\b,\u0010]\u001a\u0004\bx\u00104¨\u0006{"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "", "", "status", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "backgroundImage", "", "Landroidx/compose/ui/graphics/i0;", "backgroundGradient", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "headerText", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "headerIcon", "title", "subtitle", "arrivalTime", "primaryCTATitle", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "primaryDeepLink", "secondaryCTATitle", "secondaryDeepLink", "Lkotlin/Function1;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "destination", "", "premierPassBannerAction", "peekMenuTitle", "Ljava/util/Date;", "startDate", "imageAsset", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "guests", "", "isRedeemed", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassDisplay;", "premierPassDisplay", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "analyticsTrackAction", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifiableOrders", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassBannerPeekMenuOption;", "peekMenuOptions", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Action$DeepLink;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Action$DeepLink;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Date;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/util/List;ZLcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassDisplay;Lkotlin/jvm/functions/Function2;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "component3", "()Ljava/util/List;", "component4", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component5", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "component6", "component7", "component8", "component9", "component10", "()Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "component11", "component12", "component13", "()Lkotlin/jvm/functions/Function1;", "component14", "component15", "()Ljava/util/Date;", "component16", "component17", "component18", "()Z", "component19", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassDisplay;", "component20", "()Lkotlin/jvm/functions/Function2;", "component21", "component22", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Action$DeepLink;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Action$DeepLink;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Date;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/util/List;ZLcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassDisplay;Lkotlin/jvm/functions/Function2;Ljava/util/List;Ljava/util/List;)Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getBackgroundImage", "Ljava/util/List;", "getBackgroundGradient", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeaderText", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "getHeaderIcon", "getTitle", "getSubtitle", "getArrivalTime", "getPrimaryCTATitle", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "getPrimaryDeepLink", "getSecondaryCTATitle", "getSecondaryDeepLink", "Lkotlin/jvm/functions/Function1;", "getPremierPassBannerAction", "getPeekMenuTitle", "Ljava/util/Date;", "getStartDate", "getImageAsset", "getGuests", "Z", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassDisplay;", "getPremierPassDisplay", "Lkotlin/jvm/functions/Function2;", "getAnalyticsTrackAction", "getModifiableOrders", "getPeekMenuOptions", "PremierPassDisplay", "PremierPassBannerPeekMenuOption", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderPremierPassBannerContent {
    public static final int $stable = 8;

    @NotNull
    private final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction;

    @NotNull
    private final String arrivalTime;

    @Nullable
    private final List<i0> backgroundGradient;

    @Nullable
    private final MAAssetType.MAImageAsset backgroundImage;

    @NotNull
    private final List<V3LinkedGuest> guests;

    @Nullable
    private final MAImageAssetType.MAPeptasiaIcon headerIcon;

    @NotNull
    private final TextWithAccessibility headerText;

    @NotNull
    private final MAAssetType.MAImageAsset imageAsset;
    private final boolean isRedeemed;

    @Nullable
    private final List<OrderDetails> modifiableOrders;

    @NotNull
    private final List<PremierPassBannerPeekMenuOption> peekMenuOptions;

    @NotNull
    private final TextWithAccessibility peekMenuTitle;

    @NotNull
    private final Function1<Action.DeepLink, Unit> premierPassBannerAction;

    @Nullable
    private final PremierPassDisplay premierPassDisplay;

    @NotNull
    private final String primaryCTATitle;

    @NotNull
    private final Action.DeepLink primaryDeepLink;

    @Nullable
    private final String secondaryCTATitle;

    @Nullable
    private final Action.DeepLink secondaryDeepLink;

    @NotNull
    private final Date startDate;

    @NotNull
    private final String status;

    @NotNull
    private final TextWithAccessibility subtitle;

    @NotNull
    private final TextWithAccessibility title;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassDisplay;", "", "modifiable", "", "productContentId", "", "ellipsesMenuButtonAccessibilityLabel", "parkName", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModifiable", "()Z", "getProductContentId", "()Ljava/lang/String;", "getEllipsesMenuButtonAccessibilityLabel", "getParkName", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class PremierPassDisplay {
        public static final int $stable = 0;

        @NotNull
        private final String ellipsesMenuButtonAccessibilityLabel;
        private final boolean modifiable;

        @NotNull
        private final String parkName;

        @Nullable
        private final String productContentId;

        public PremierPassDisplay(boolean z, @Nullable String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str2, "ellipsesMenuButtonAccessibilityLabel");
            Intrinsics.checkNotNullParameter(str3, "parkName");
            this.modifiable = z;
            this.productContentId = str;
            this.ellipsesMenuButtonAccessibilityLabel = str2;
            this.parkName = str3;
        }

        public static /* synthetic */ PremierPassDisplay copy$default(PremierPassDisplay premierPassDisplay, boolean z, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = premierPassDisplay.modifiable;
            }
            if ((i & 2) != 0) {
                str = premierPassDisplay.productContentId;
            }
            if ((i & 4) != 0) {
                str2 = premierPassDisplay.ellipsesMenuButtonAccessibilityLabel;
            }
            if ((i & 8) != 0) {
                str3 = premierPassDisplay.parkName;
            }
            return premierPassDisplay.copy(z, str, str2, str3);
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

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final PremierPassDisplay copy(boolean modifiable, @Nullable String productContentId, @NotNull String ellipsesMenuButtonAccessibilityLabel, @NotNull String parkName) {
            Intrinsics.checkNotNullParameter(ellipsesMenuButtonAccessibilityLabel, "ellipsesMenuButtonAccessibilityLabel");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            return new PremierPassDisplay(modifiable, productContentId, ellipsesMenuButtonAccessibilityLabel, parkName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierPassDisplay)) {
                return false;
            }
            PremierPassDisplay premierPassDisplay = (PremierPassDisplay) other;
            return this.modifiable == premierPassDisplay.modifiable && Intrinsics.areEqual(this.productContentId, premierPassDisplay.productContentId) && Intrinsics.areEqual(this.ellipsesMenuButtonAccessibilityLabel, premierPassDisplay.ellipsesMenuButtonAccessibilityLabel) && Intrinsics.areEqual(this.parkName, premierPassDisplay.parkName);
        }

        @NotNull
        public final String getEllipsesMenuButtonAccessibilityLabel() {
            return this.ellipsesMenuButtonAccessibilityLabel;
        }

        public final boolean getModifiable() {
            return this.modifiable;
        }

        @NotNull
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
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ellipsesMenuButtonAccessibilityLabel.hashCode()) * 31) + this.parkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "PremierPassDisplay(modifiable=" + this.modifiable + ", productContentId=" + this.productContentId + ", ellipsesMenuButtonAccessibilityLabel=" + this.ellipsesMenuButtonAccessibilityLabel + ", parkName=" + this.parkName + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommenderPremierPassBannerContent(@NotNull String str, @Nullable MAAssetType.MAImageAsset mAImageAsset, @Nullable List<i0> list, @NotNull TextWithAccessibility textWithAccessibility, @Nullable MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str2, @NotNull String str3, @NotNull Action.DeepLink deepLink, @Nullable String str4, @Nullable Action.DeepLink deepLink2, @NotNull Function1<? super Action.DeepLink, Unit> function1, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull Date date, @NotNull MAAssetType.MAImageAsset mAImageAsset2, @NotNull List<V3LinkedGuest> list2, boolean z, @Nullable PremierPassDisplay premierPassDisplay, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function2, @Nullable List<OrderDetails> list3, @NotNull List<PremierPassBannerPeekMenuOption> list4) {
        Intrinsics.checkNotNullParameter(str, "status");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "subtitle");
        Intrinsics.checkNotNullParameter(str2, "arrivalTime");
        Intrinsics.checkNotNullParameter(str3, "primaryCTATitle");
        Intrinsics.checkNotNullParameter(deepLink, "primaryDeepLink");
        Intrinsics.checkNotNullParameter(function1, "premierPassBannerAction");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "peekMenuTitle");
        Intrinsics.checkNotNullParameter(date, "startDate");
        Intrinsics.checkNotNullParameter(mAImageAsset2, "imageAsset");
        Intrinsics.checkNotNullParameter(list2, "guests");
        Intrinsics.checkNotNullParameter(function2, "analyticsTrackAction");
        Intrinsics.checkNotNullParameter(list4, "peekMenuOptions");
        this.status = str;
        this.backgroundImage = mAImageAsset;
        this.backgroundGradient = list;
        this.headerText = textWithAccessibility;
        this.headerIcon = mAPeptasiaIcon;
        this.title = textWithAccessibility2;
        this.subtitle = textWithAccessibility3;
        this.arrivalTime = str2;
        this.primaryCTATitle = str3;
        this.primaryDeepLink = deepLink;
        this.secondaryCTATitle = str4;
        this.secondaryDeepLink = deepLink2;
        this.premierPassBannerAction = function1;
        this.peekMenuTitle = textWithAccessibility4;
        this.startDate = date;
        this.imageAsset = mAImageAsset2;
        this.guests = list2;
        this.isRedeemed = z;
        this.premierPassDisplay = premierPassDisplay;
        this.analyticsTrackAction = function2;
        this.modifiableOrders = list3;
        this.peekMenuOptions = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderPremierPassBannerContent copy$default(RecommenderPremierPassBannerContent recommenderPremierPassBannerContent, String str, MAAssetType.MAImageAsset mAImageAsset, List list, TextWithAccessibility textWithAccessibility, MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, String str2, String str3, Action.DeepLink deepLink, String str4, Action.DeepLink deepLink2, Function1 function1, TextWithAccessibility textWithAccessibility4, Date date, MAAssetType.MAImageAsset mAImageAsset2, List list2, boolean z, PremierPassDisplay premierPassDisplay, Function2 function2, List list3, List list4, int i, Object obj) {
        List list5;
        List list6;
        String str5 = (i & 1) != 0 ? recommenderPremierPassBannerContent.status : str;
        MAAssetType.MAImageAsset mAImageAsset3 = (i & 2) != 0 ? recommenderPremierPassBannerContent.backgroundImage : mAImageAsset;
        List list7 = (i & 4) != 0 ? recommenderPremierPassBannerContent.backgroundGradient : list;
        TextWithAccessibility textWithAccessibility5 = (i & 8) != 0 ? recommenderPremierPassBannerContent.headerText : textWithAccessibility;
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon2 = (i & 16) != 0 ? recommenderPremierPassBannerContent.headerIcon : mAPeptasiaIcon;
        TextWithAccessibility textWithAccessibility6 = (i & 32) != 0 ? recommenderPremierPassBannerContent.title : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility7 = (i & 64) != 0 ? recommenderPremierPassBannerContent.subtitle : textWithAccessibility3;
        String str6 = (i & 128) != 0 ? recommenderPremierPassBannerContent.arrivalTime : str2;
        String str7 = (i & 256) != 0 ? recommenderPremierPassBannerContent.primaryCTATitle : str3;
        Action.DeepLink deepLink3 = (i & 512) != 0 ? recommenderPremierPassBannerContent.primaryDeepLink : deepLink;
        String str8 = (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderPremierPassBannerContent.secondaryCTATitle : str4;
        Action.DeepLink deepLink4 = (i & 2048) != 0 ? recommenderPremierPassBannerContent.secondaryDeepLink : deepLink2;
        Function1 function3 = (i & 4096) != 0 ? recommenderPremierPassBannerContent.premierPassBannerAction : function1;
        TextWithAccessibility textWithAccessibility8 = (i & 8192) != 0 ? recommenderPremierPassBannerContent.peekMenuTitle : textWithAccessibility4;
        String str9 = str5;
        Date date2 = (i & 16384) != 0 ? recommenderPremierPassBannerContent.startDate : date;
        MAAssetType.MAImageAsset mAImageAsset4 = (i & 32768) != 0 ? recommenderPremierPassBannerContent.imageAsset : mAImageAsset2;
        List list8 = (i & 65536) != 0 ? recommenderPremierPassBannerContent.guests : list2;
        boolean z2 = (i & 131072) != 0 ? recommenderPremierPassBannerContent.isRedeemed : z;
        PremierPassDisplay premierPassDisplay2 = (i & 262144) != 0 ? recommenderPremierPassBannerContent.premierPassDisplay : premierPassDisplay;
        Function2 function4 = (i & 524288) != 0 ? recommenderPremierPassBannerContent.analyticsTrackAction : function2;
        List list9 = (i & 1048576) != 0 ? recommenderPremierPassBannerContent.modifiableOrders : list3;
        if ((i & 2097152) != 0) {
            list6 = list9;
            list5 = recommenderPremierPassBannerContent.peekMenuOptions;
        } else {
            list5 = list4;
            list6 = list9;
        }
        return recommenderPremierPassBannerContent.copy(str9, mAImageAsset3, list7, textWithAccessibility5, mAPeptasiaIcon2, textWithAccessibility6, textWithAccessibility7, str6, str7, deepLink3, str8, deepLink4, function3, textWithAccessibility8, date2, mAImageAsset4, list8, z2, premierPassDisplay2, function4, list6, list5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Action.DeepLink getPrimaryDeepLink() {
        return this.primaryDeepLink;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Action.DeepLink getSecondaryDeepLink() {
        return this.secondaryDeepLink;
    }

    @NotNull
    public final Function1<Action.DeepLink, Unit> component13() {
        return this.premierPassBannerAction;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextWithAccessibility getPeekMenuTitle() {
        return this.peekMenuTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final MAAssetType.MAImageAsset getImageAsset() {
        return this.imageAsset;
    }

    @NotNull
    public final List<V3LinkedGuest> component17() {
        return this.guests;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsRedeemed() {
        return this.isRedeemed;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final PremierPassDisplay getPremierPassDisplay() {
        return this.premierPassDisplay;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType.MAImageAsset getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> component20() {
        return this.analyticsTrackAction;
    }

    @Nullable
    public final List<OrderDetails> component21() {
        return this.modifiableOrders;
    }

    @NotNull
    public final List<PremierPassBannerPeekMenuOption> component22() {
        return this.peekMenuOptions;
    }

    @Nullable
    public final List<i0> component3() {
        return this.backgroundGradient;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAImageAssetType.MAPeptasiaIcon getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getArrivalTime() {
        return this.arrivalTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @NotNull
    public final RecommenderPremierPassBannerContent copy(@NotNull String status, @Nullable MAAssetType.MAImageAsset backgroundImage, @Nullable List<i0> backgroundGradient, @NotNull TextWithAccessibility headerText, @Nullable MAImageAssetType.MAPeptasiaIcon headerIcon, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility subtitle, @NotNull String arrivalTime, @NotNull String primaryCTATitle, @NotNull Action.DeepLink primaryDeepLink, @Nullable String secondaryCTATitle, @Nullable Action.DeepLink secondaryDeepLink, @NotNull Function1<? super Action.DeepLink, Unit> premierPassBannerAction, @NotNull TextWithAccessibility peekMenuTitle, @NotNull Date startDate, @NotNull MAAssetType.MAImageAsset imageAsset, @NotNull List<V3LinkedGuest> guests, boolean isRedeemed, @Nullable PremierPassDisplay premierPassDisplay, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, @Nullable List<OrderDetails> modifiableOrders, @NotNull List<PremierPassBannerPeekMenuOption> peekMenuOptions) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(arrivalTime, "arrivalTime");
        Intrinsics.checkNotNullParameter(primaryCTATitle, "primaryCTATitle");
        Intrinsics.checkNotNullParameter(primaryDeepLink, "primaryDeepLink");
        Intrinsics.checkNotNullParameter(premierPassBannerAction, "premierPassBannerAction");
        Intrinsics.checkNotNullParameter(peekMenuTitle, "peekMenuTitle");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
        Intrinsics.checkNotNullParameter(peekMenuOptions, "peekMenuOptions");
        return new RecommenderPremierPassBannerContent(status, backgroundImage, backgroundGradient, headerText, headerIcon, title, subtitle, arrivalTime, primaryCTATitle, primaryDeepLink, secondaryCTATitle, secondaryDeepLink, premierPassBannerAction, peekMenuTitle, startDate, imageAsset, guests, isRedeemed, premierPassDisplay, analyticsTrackAction, modifiableOrders, peekMenuOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPremierPassBannerContent)) {
            return false;
        }
        RecommenderPremierPassBannerContent recommenderPremierPassBannerContent = (RecommenderPremierPassBannerContent) other;
        return Intrinsics.areEqual(this.status, recommenderPremierPassBannerContent.status) && Intrinsics.areEqual(this.backgroundImage, recommenderPremierPassBannerContent.backgroundImage) && Intrinsics.areEqual(this.backgroundGradient, recommenderPremierPassBannerContent.backgroundGradient) && Intrinsics.areEqual(this.headerText, recommenderPremierPassBannerContent.headerText) && Intrinsics.areEqual(this.headerIcon, recommenderPremierPassBannerContent.headerIcon) && Intrinsics.areEqual(this.title, recommenderPremierPassBannerContent.title) && Intrinsics.areEqual(this.subtitle, recommenderPremierPassBannerContent.subtitle) && Intrinsics.areEqual(this.arrivalTime, recommenderPremierPassBannerContent.arrivalTime) && Intrinsics.areEqual(this.primaryCTATitle, recommenderPremierPassBannerContent.primaryCTATitle) && Intrinsics.areEqual(this.primaryDeepLink, recommenderPremierPassBannerContent.primaryDeepLink) && Intrinsics.areEqual(this.secondaryCTATitle, recommenderPremierPassBannerContent.secondaryCTATitle) && Intrinsics.areEqual(this.secondaryDeepLink, recommenderPremierPassBannerContent.secondaryDeepLink) && Intrinsics.areEqual(this.premierPassBannerAction, recommenderPremierPassBannerContent.premierPassBannerAction) && Intrinsics.areEqual(this.peekMenuTitle, recommenderPremierPassBannerContent.peekMenuTitle) && Intrinsics.areEqual(this.startDate, recommenderPremierPassBannerContent.startDate) && Intrinsics.areEqual(this.imageAsset, recommenderPremierPassBannerContent.imageAsset) && Intrinsics.areEqual(this.guests, recommenderPremierPassBannerContent.guests) && this.isRedeemed == recommenderPremierPassBannerContent.isRedeemed && Intrinsics.areEqual(this.premierPassDisplay, recommenderPremierPassBannerContent.premierPassDisplay) && Intrinsics.areEqual(this.analyticsTrackAction, recommenderPremierPassBannerContent.analyticsTrackAction) && Intrinsics.areEqual(this.modifiableOrders, recommenderPremierPassBannerContent.modifiableOrders) && Intrinsics.areEqual(this.peekMenuOptions, recommenderPremierPassBannerContent.peekMenuOptions);
    }

    @NotNull
    public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getAnalyticsTrackAction() {
        return this.analyticsTrackAction;
    }

    @NotNull
    public final String getArrivalTime() {
        return this.arrivalTime;
    }

    @Nullable
    public final List<i0> getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    public final MAAssetType.MAImageAsset getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    public final List<V3LinkedGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final MAImageAssetType.MAPeptasiaIcon getHeaderIcon() {
        return this.headerIcon;
    }

    @NotNull
    public final TextWithAccessibility getHeaderText() {
        return this.headerText;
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
    public final List<PremierPassBannerPeekMenuOption> getPeekMenuOptions() {
        return this.peekMenuOptions;
    }

    @NotNull
    public final TextWithAccessibility getPeekMenuTitle() {
        return this.peekMenuTitle;
    }

    @NotNull
    public final Function1<Action.DeepLink, Unit> getPremierPassBannerAction() {
        return this.premierPassBannerAction;
    }

    @Nullable
    public final PremierPassDisplay getPremierPassDisplay() {
        return this.premierPassDisplay;
    }

    @NotNull
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @NotNull
    public final Action.DeepLink getPrimaryDeepLink() {
        return this.primaryDeepLink;
    }

    @Nullable
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @Nullable
    public final Action.DeepLink getSecondaryDeepLink() {
        return this.secondaryDeepLink;
    }

    @NotNull
    public final Date getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final TextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        MAAssetType.MAImageAsset mAImageAsset = this.backgroundImage;
        int iHashCode2 = (iHashCode + (mAImageAsset == null ? 0 : mAImageAsset.hashCode())) * 31;
        List<i0> list = this.backgroundGradient;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.headerText.hashCode()) * 31;
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = this.headerIcon;
        int iHashCode4 = (((((((((((iHashCode3 + (mAPeptasiaIcon == null ? 0 : mAPeptasiaIcon.hashCode())) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.arrivalTime.hashCode()) * 31) + this.primaryCTATitle.hashCode()) * 31) + this.primaryDeepLink.hashCode()) * 31;
        String str = this.secondaryCTATitle;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Action.DeepLink deepLink = this.secondaryDeepLink;
        int iHashCode6 = (((((((((((((iHashCode5 + (deepLink == null ? 0 : deepLink.hashCode())) * 31) + this.premierPassBannerAction.hashCode()) * 31) + this.peekMenuTitle.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.imageAsset.hashCode()) * 31) + this.guests.hashCode()) * 31) + Boolean.hashCode(this.isRedeemed)) * 31;
        PremierPassDisplay premierPassDisplay = this.premierPassDisplay;
        int iHashCode7 = (((iHashCode6 + (premierPassDisplay == null ? 0 : premierPassDisplay.hashCode())) * 31) + this.analyticsTrackAction.hashCode()) * 31;
        List<OrderDetails> list2 = this.modifiableOrders;
        return ((iHashCode7 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.peekMenuOptions.hashCode();
    }

    public final boolean isRedeemed() {
        return this.isRedeemed;
    }

    @NotNull
    public String toString() {
        return "RecommenderPremierPassBannerContent(status=" + this.status + ", backgroundImage=" + this.backgroundImage + ", backgroundGradient=" + this.backgroundGradient + ", headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", arrivalTime=" + this.arrivalTime + ", primaryCTATitle=" + this.primaryCTATitle + ", primaryDeepLink=" + this.primaryDeepLink + ", secondaryCTATitle=" + this.secondaryCTATitle + ", secondaryDeepLink=" + this.secondaryDeepLink + ", premierPassBannerAction=" + this.premierPassBannerAction + ", peekMenuTitle=" + this.peekMenuTitle + ", startDate=" + this.startDate + ", imageAsset=" + this.imageAsset + ", guests=" + this.guests + ", isRedeemed=" + this.isRedeemed + ", premierPassDisplay=" + this.premierPassDisplay + ", analyticsTrackAction=" + this.analyticsTrackAction + ", modifiableOrders=" + this.modifiableOrders + ", peekMenuOptions=" + this.peekMenuOptions + ")";
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassBannerPeekMenuOption;", "", "type", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "headerIcon", "", "deepLink", "<init>", "(Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeaderIcon", "()Ljava/lang/String;", "getDeepLink", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class PremierPassBannerPeekMenuOption {
        public static final int $stable = 8;

        @Nullable
        private final String deepLink;

        @NotNull
        private final String headerIcon;

        @NotNull
        private final TextWithAccessibility title;

        @NotNull
        private final SubMenuType type;

        public PremierPassBannerPeekMenuOption(@NotNull SubMenuType subMenuType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(subMenuType, "type");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(str, "headerIcon");
            this.type = subMenuType;
            this.title = textWithAccessibility;
            this.headerIcon = str;
            this.deepLink = str2;
        }

        public static /* synthetic */ PremierPassBannerPeekMenuOption copy$default(PremierPassBannerPeekMenuOption premierPassBannerPeekMenuOption, SubMenuType subMenuType, TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                subMenuType = premierPassBannerPeekMenuOption.type;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = premierPassBannerPeekMenuOption.title;
            }
            if ((i & 4) != 0) {
                str = premierPassBannerPeekMenuOption.headerIcon;
            }
            if ((i & 8) != 0) {
                str2 = premierPassBannerPeekMenuOption.deepLink;
            }
            return premierPassBannerPeekMenuOption.copy(subMenuType, textWithAccessibility, str, str2);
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

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeaderIcon() {
            return this.headerIcon;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final PremierPassBannerPeekMenuOption copy(@NotNull SubMenuType type, @NotNull TextWithAccessibility title, @NotNull String headerIcon, @Nullable String deepLink) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
            return new PremierPassBannerPeekMenuOption(type, title, headerIcon, deepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierPassBannerPeekMenuOption)) {
                return false;
            }
            PremierPassBannerPeekMenuOption premierPassBannerPeekMenuOption = (PremierPassBannerPeekMenuOption) other;
            return this.type == premierPassBannerPeekMenuOption.type && Intrinsics.areEqual(this.title, premierPassBannerPeekMenuOption.title) && Intrinsics.areEqual(this.headerIcon, premierPassBannerPeekMenuOption.headerIcon) && Intrinsics.areEqual(this.deepLink, premierPassBannerPeekMenuOption.deepLink);
        }

        @Nullable
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final String getHeaderIcon() {
            return this.headerIcon;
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
            int iHashCode = ((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.headerIcon.hashCode()) * 31;
            String str = this.deepLink;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PremierPassBannerPeekMenuOption(type=" + this.type + ", title=" + this.title + ", headerIcon=" + this.headerIcon + ", deepLink=" + this.deepLink + ")";
        }

        public /* synthetic */ PremierPassBannerPeekMenuOption(SubMenuType subMenuType, TextWithAccessibility textWithAccessibility, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(subMenuType, textWithAccessibility, str, (i & 8) != 0 ? null : str2);
        }
    }
}
