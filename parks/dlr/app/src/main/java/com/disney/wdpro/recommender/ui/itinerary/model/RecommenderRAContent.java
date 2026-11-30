package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.utils.VQTypeEnum;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002VWBç\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a\u0012\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u001c0\u001a\u0012\u001c\u0010\u001e\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020\u0015¢\u0006\u0004\b#\u0010$J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\u0019\u0010C\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\fHÆ\u0003J\u0015\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0011HÆ\u0003J\t\u0010H\u001a\u00020\u0013HÆ\u0003J\t\u0010I\u001a\u00020\u0015HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u0015\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aHÆ\u0003J\u0017\u0010M\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u001c0\u001aHÆ\u0003J\u001f\u0010N\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001fHÆ\u0003J\t\u0010O\u001a\u00020\u0015HÆ\u0003J\u008b\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00032\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u001c0\u001a2\u001e\b\u0002\u0010\u001e\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020\u0015HÆ\u0001J\u0013\u0010Q\u001a\u00020\u00152\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010S\u001a\u00020THÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u00105R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001f\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\b\n\u0000\u001a\u0004\b;\u0010:R'\u0010\u001e\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\"\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\"\u00105¨\u0006X"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent;", "", "ctaTitle", "", "deepLink", "description", "title", "headerContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$HeaderContent;", "image", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "raBullets", "dashboardImageUrl", "recommendedActivityType", "parkContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$ParkContent;", "itineraryDateOrSelectedDate", "Ljava/util/Date;", "isOnboarded", "", "vqTypeEnum", "Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "ellipsesMenuButtonAccessibilityLabel", "onRACardTapped", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "", "onRACardRemoved", "analyticsTrackAction", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "isParkHopEligible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$HeaderContent;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$ParkContent;Ljava/util/Date;ZLcom/disney/wdpro/recommender/core/utils/VQTypeEnum;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Z)V", "getCtaTitle", "()Ljava/lang/String;", "getDeepLink", "getDescription", "getTitle", "getHeaderContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$HeaderContent;", "getImage", "()Ljava/util/Map;", "getRaBullets", "getDashboardImageUrl", "getRecommendedActivityType", "getParkContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$ParkContent;", "getItineraryDateOrSelectedDate", "()Ljava/util/Date;", "()Z", "getVqTypeEnum", "()Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "getEllipsesMenuButtonAccessibilityLabel", "getOnRACardTapped", "()Lkotlin/jvm/functions/Function1;", "getOnRACardRemoved", "getAnalyticsTrackAction", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "", "toString", "HeaderContent", "ParkContent", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderRAContent {
    public static final int $stable = 8;

    @Nullable
    private final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction;

    @NotNull
    private final String ctaTitle;

    @NotNull
    private final String dashboardImageUrl;

    @NotNull
    private final String deepLink;

    @NotNull
    private final String description;

    @NotNull
    private final String ellipsesMenuButtonAccessibilityLabel;

    @NotNull
    private final HeaderContent headerContent;

    @NotNull
    private final Map<String, MediaFileData> image;
    private final boolean isOnboarded;
    private final boolean isParkHopEligible;

    @NotNull
    private final Date itineraryDateOrSelectedDate;

    @NotNull
    private final Function1<String, Unit> onRACardRemoved;

    @NotNull
    private final Function1<Action.DeepLink, Unit> onRACardTapped;

    @NotNull
    private final ParkContent parkContent;

    @NotNull
    private final Map<String, String> raBullets;

    @NotNull
    private final String recommendedActivityType;

    @NotNull
    private final String title;

    @Nullable
    private final VQTypeEnum vqTypeEnum;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$HeaderContent;", "", "headerText", "", "headerIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getHeaderIcon", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class HeaderContent {
        public static final int $stable = 0;

        @NotNull
        private final String headerIcon;

        @NotNull
        private final String headerText;

        public HeaderContent(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "headerText");
            Intrinsics.checkNotNullParameter(str2, "headerIcon");
            this.headerText = str;
            this.headerIcon = str2;
        }

        public static /* synthetic */ HeaderContent copy$default(HeaderContent headerContent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = headerContent.headerText;
            }
            if ((i & 2) != 0) {
                str2 = headerContent.headerIcon;
            }
            return headerContent.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeaderIcon() {
            return this.headerIcon;
        }

        @NotNull
        public final HeaderContent copy(@NotNull String headerText, @NotNull String headerIcon) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
            return new HeaderContent(headerText, headerIcon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderContent)) {
                return false;
            }
            HeaderContent headerContent = (HeaderContent) other;
            return Intrinsics.areEqual(this.headerText, headerContent.headerText) && Intrinsics.areEqual(this.headerIcon, headerContent.headerIcon);
        }

        @NotNull
        public final String getHeaderIcon() {
            return this.headerIcon;
        }

        @NotNull
        public final String getHeaderText() {
            return this.headerText;
        }

        public int hashCode() {
            return (this.headerText.hashCode() * 31) + this.headerIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeaderContent(headerText=" + this.headerText + ", headerIcon=" + this.headerIcon + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderRAContent$ParkContent;", "", RecommenderServiceConstants.PARK_ID, "", "selectedParkName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getSelectedParkName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ParkContent {
        public static final int $stable = 0;

        @Nullable
        private final String parkId;

        @NotNull
        private final String selectedParkName;

        public ParkContent(@Nullable String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str2, "selectedParkName");
            this.parkId = str;
            this.selectedParkName = str2;
        }

        public static /* synthetic */ ParkContent copy$default(ParkContent parkContent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = parkContent.parkId;
            }
            if ((i & 2) != 0) {
                str2 = parkContent.selectedParkName;
            }
            return parkContent.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSelectedParkName() {
            return this.selectedParkName;
        }

        @NotNull
        public final ParkContent copy(@Nullable String parkId, @NotNull String selectedParkName) {
            Intrinsics.checkNotNullParameter(selectedParkName, "selectedParkName");
            return new ParkContent(parkId, selectedParkName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParkContent)) {
                return false;
            }
            ParkContent parkContent = (ParkContent) other;
            return Intrinsics.areEqual(this.parkId, parkContent.parkId) && Intrinsics.areEqual(this.selectedParkName, parkContent.selectedParkName);
        }

        @Nullable
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final String getSelectedParkName() {
            return this.selectedParkName;
        }

        public int hashCode() {
            String str = this.parkId;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.selectedParkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ParkContent(parkId=" + this.parkId + ", selectedParkName=" + this.selectedParkName + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecommenderRAContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull HeaderContent headerContent, @NotNull Map<String, MediaFileData> map, @NotNull Map<String, String> map2, @NotNull String str5, @NotNull String str6, @NotNull ParkContent parkContent, @NotNull Date date, boolean z, @Nullable VQTypeEnum vQTypeEnum, @NotNull String str7, @NotNull Function1<? super Action.DeepLink, Unit> function1, @NotNull Function1<? super String, Unit> function2, @Nullable Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function3, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "ctaTitle");
        Intrinsics.checkNotNullParameter(str2, "deepLink");
        Intrinsics.checkNotNullParameter(str3, "description");
        Intrinsics.checkNotNullParameter(str4, "title");
        Intrinsics.checkNotNullParameter(headerContent, "headerContent");
        Intrinsics.checkNotNullParameter(map, "image");
        Intrinsics.checkNotNullParameter(map2, "raBullets");
        Intrinsics.checkNotNullParameter(str5, "dashboardImageUrl");
        Intrinsics.checkNotNullParameter(str6, "recommendedActivityType");
        Intrinsics.checkNotNullParameter(parkContent, "parkContent");
        Intrinsics.checkNotNullParameter(date, "itineraryDateOrSelectedDate");
        Intrinsics.checkNotNullParameter(str7, "ellipsesMenuButtonAccessibilityLabel");
        Intrinsics.checkNotNullParameter(function1, "onRACardTapped");
        Intrinsics.checkNotNullParameter(function2, "onRACardRemoved");
        this.ctaTitle = str;
        this.deepLink = str2;
        this.description = str3;
        this.title = str4;
        this.headerContent = headerContent;
        this.image = map;
        this.raBullets = map2;
        this.dashboardImageUrl = str5;
        this.recommendedActivityType = str6;
        this.parkContent = parkContent;
        this.itineraryDateOrSelectedDate = date;
        this.isOnboarded = z;
        this.vqTypeEnum = vQTypeEnum;
        this.ellipsesMenuButtonAccessibilityLabel = str7;
        this.onRACardTapped = function1;
        this.onRACardRemoved = function2;
        this.analyticsTrackAction = function3;
        this.isParkHopEligible = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommenderRAContent copy$default(RecommenderRAContent recommenderRAContent, String str, String str2, String str3, String str4, HeaderContent headerContent, Map map, Map map2, String str5, String str6, ParkContent parkContent, Date date, boolean z, VQTypeEnum vQTypeEnum, String str7, Function1 function1, Function1 function2, Function2 function3, boolean z2, int i, Object obj) {
        boolean z3;
        Function2 function4;
        String str8 = (i & 1) != 0 ? recommenderRAContent.ctaTitle : str;
        String str9 = (i & 2) != 0 ? recommenderRAContent.deepLink : str2;
        String str10 = (i & 4) != 0 ? recommenderRAContent.description : str3;
        String str11 = (i & 8) != 0 ? recommenderRAContent.title : str4;
        HeaderContent headerContent2 = (i & 16) != 0 ? recommenderRAContent.headerContent : headerContent;
        Map map3 = (i & 32) != 0 ? recommenderRAContent.image : map;
        Map map4 = (i & 64) != 0 ? recommenderRAContent.raBullets : map2;
        String str12 = (i & 128) != 0 ? recommenderRAContent.dashboardImageUrl : str5;
        String str13 = (i & 256) != 0 ? recommenderRAContent.recommendedActivityType : str6;
        ParkContent parkContent2 = (i & 512) != 0 ? recommenderRAContent.parkContent : parkContent;
        Date date2 = (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? recommenderRAContent.itineraryDateOrSelectedDate : date;
        boolean z4 = (i & 2048) != 0 ? recommenderRAContent.isOnboarded : z;
        VQTypeEnum vQTypeEnum2 = (i & 4096) != 0 ? recommenderRAContent.vqTypeEnum : vQTypeEnum;
        String str14 = (i & 8192) != 0 ? recommenderRAContent.ellipsesMenuButtonAccessibilityLabel : str7;
        String str15 = str8;
        Function1 function5 = (i & 16384) != 0 ? recommenderRAContent.onRACardTapped : function1;
        Function1 function6 = (i & 32768) != 0 ? recommenderRAContent.onRACardRemoved : function2;
        Function2 function7 = (i & 65536) != 0 ? recommenderRAContent.analyticsTrackAction : function3;
        if ((i & 131072) != 0) {
            function4 = function7;
            z3 = recommenderRAContent.isParkHopEligible;
        } else {
            z3 = z2;
            function4 = function7;
        }
        return recommenderRAContent.copy(str15, str9, str10, str11, headerContent2, map3, map4, str12, str13, parkContent2, date2, z4, vQTypeEnum2, str14, function5, function6, function4, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ParkContent getParkContent() {
        return this.parkContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Date getItineraryDateOrSelectedDate() {
        return this.itineraryDateOrSelectedDate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final VQTypeEnum getVqTypeEnum() {
        return this.vqTypeEnum;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEllipsesMenuButtonAccessibilityLabel() {
        return this.ellipsesMenuButtonAccessibilityLabel;
    }

    @NotNull
    public final Function1<Action.DeepLink, Unit> component15() {
        return this.onRACardTapped;
    }

    @NotNull
    public final Function1<String, Unit> component16() {
        return this.onRACardRemoved;
    }

    @Nullable
    public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> component17() {
        return this.analyticsTrackAction;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HeaderContent getHeaderContent() {
        return this.headerContent;
    }

    @NotNull
    public final Map<String, MediaFileData> component6() {
        return this.image;
    }

    @NotNull
    public final Map<String, String> component7() {
        return this.raBullets;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDashboardImageUrl() {
        return this.dashboardImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRecommendedActivityType() {
        return this.recommendedActivityType;
    }

    @NotNull
    public final RecommenderRAContent copy(@NotNull String ctaTitle, @NotNull String deepLink, @NotNull String description, @NotNull String title, @NotNull HeaderContent headerContent, @NotNull Map<String, MediaFileData> image, @NotNull Map<String, String> raBullets, @NotNull String dashboardImageUrl, @NotNull String recommendedActivityType, @NotNull ParkContent parkContent, @NotNull Date itineraryDateOrSelectedDate, boolean isOnboarded, @Nullable VQTypeEnum vqTypeEnum, @NotNull String ellipsesMenuButtonAccessibilityLabel, @NotNull Function1<? super Action.DeepLink, Unit> onRACardTapped, @NotNull Function1<? super String, Unit> onRACardRemoved, @Nullable Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, boolean isParkHopEligible) {
        Intrinsics.checkNotNullParameter(ctaTitle, "ctaTitle");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(headerContent, "headerContent");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(raBullets, "raBullets");
        Intrinsics.checkNotNullParameter(dashboardImageUrl, "dashboardImageUrl");
        Intrinsics.checkNotNullParameter(recommendedActivityType, "recommendedActivityType");
        Intrinsics.checkNotNullParameter(parkContent, "parkContent");
        Intrinsics.checkNotNullParameter(itineraryDateOrSelectedDate, "itineraryDateOrSelectedDate");
        Intrinsics.checkNotNullParameter(ellipsesMenuButtonAccessibilityLabel, "ellipsesMenuButtonAccessibilityLabel");
        Intrinsics.checkNotNullParameter(onRACardTapped, "onRACardTapped");
        Intrinsics.checkNotNullParameter(onRACardRemoved, "onRACardRemoved");
        return new RecommenderRAContent(ctaTitle, deepLink, description, title, headerContent, image, raBullets, dashboardImageUrl, recommendedActivityType, parkContent, itineraryDateOrSelectedDate, isOnboarded, vqTypeEnum, ellipsesMenuButtonAccessibilityLabel, onRACardTapped, onRACardRemoved, analyticsTrackAction, isParkHopEligible);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderRAContent)) {
            return false;
        }
        RecommenderRAContent recommenderRAContent = (RecommenderRAContent) other;
        return Intrinsics.areEqual(this.ctaTitle, recommenderRAContent.ctaTitle) && Intrinsics.areEqual(this.deepLink, recommenderRAContent.deepLink) && Intrinsics.areEqual(this.description, recommenderRAContent.description) && Intrinsics.areEqual(this.title, recommenderRAContent.title) && Intrinsics.areEqual(this.headerContent, recommenderRAContent.headerContent) && Intrinsics.areEqual(this.image, recommenderRAContent.image) && Intrinsics.areEqual(this.raBullets, recommenderRAContent.raBullets) && Intrinsics.areEqual(this.dashboardImageUrl, recommenderRAContent.dashboardImageUrl) && Intrinsics.areEqual(this.recommendedActivityType, recommenderRAContent.recommendedActivityType) && Intrinsics.areEqual(this.parkContent, recommenderRAContent.parkContent) && Intrinsics.areEqual(this.itineraryDateOrSelectedDate, recommenderRAContent.itineraryDateOrSelectedDate) && this.isOnboarded == recommenderRAContent.isOnboarded && this.vqTypeEnum == recommenderRAContent.vqTypeEnum && Intrinsics.areEqual(this.ellipsesMenuButtonAccessibilityLabel, recommenderRAContent.ellipsesMenuButtonAccessibilityLabel) && Intrinsics.areEqual(this.onRACardTapped, recommenderRAContent.onRACardTapped) && Intrinsics.areEqual(this.onRACardRemoved, recommenderRAContent.onRACardRemoved) && Intrinsics.areEqual(this.analyticsTrackAction, recommenderRAContent.analyticsTrackAction) && this.isParkHopEligible == recommenderRAContent.isParkHopEligible;
    }

    @Nullable
    public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getAnalyticsTrackAction() {
        return this.analyticsTrackAction;
    }

    @NotNull
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    public final String getDashboardImageUrl() {
        return this.dashboardImageUrl;
    }

    @NotNull
    public final String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getEllipsesMenuButtonAccessibilityLabel() {
        return this.ellipsesMenuButtonAccessibilityLabel;
    }

    @NotNull
    public final HeaderContent getHeaderContent() {
        return this.headerContent;
    }

    @NotNull
    public final Map<String, MediaFileData> getImage() {
        return this.image;
    }

    @NotNull
    public final Date getItineraryDateOrSelectedDate() {
        return this.itineraryDateOrSelectedDate;
    }

    @NotNull
    public final Function1<String, Unit> getOnRACardRemoved() {
        return this.onRACardRemoved;
    }

    @NotNull
    public final Function1<Action.DeepLink, Unit> getOnRACardTapped() {
        return this.onRACardTapped;
    }

    @NotNull
    public final ParkContent getParkContent() {
        return this.parkContent;
    }

    @NotNull
    public final Map<String, String> getRaBullets() {
        return this.raBullets;
    }

    @NotNull
    public final String getRecommendedActivityType() {
        return this.recommendedActivityType;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final VQTypeEnum getVqTypeEnum() {
        return this.vqTypeEnum;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.ctaTitle.hashCode() * 31) + this.deepLink.hashCode()) * 31) + this.description.hashCode()) * 31) + this.title.hashCode()) * 31) + this.headerContent.hashCode()) * 31) + this.image.hashCode()) * 31) + this.raBullets.hashCode()) * 31) + this.dashboardImageUrl.hashCode()) * 31) + this.recommendedActivityType.hashCode()) * 31) + this.parkContent.hashCode()) * 31) + this.itineraryDateOrSelectedDate.hashCode()) * 31) + Boolean.hashCode(this.isOnboarded)) * 31;
        VQTypeEnum vQTypeEnum = this.vqTypeEnum;
        int iHashCode2 = (((((((iHashCode + (vQTypeEnum == null ? 0 : vQTypeEnum.hashCode())) * 31) + this.ellipsesMenuButtonAccessibilityLabel.hashCode()) * 31) + this.onRACardTapped.hashCode()) * 31) + this.onRACardRemoved.hashCode()) * 31;
        Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> function2 = this.analyticsTrackAction;
        return ((iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isParkHopEligible);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    public final boolean isParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    public String toString() {
        return "RecommenderRAContent(ctaTitle=" + this.ctaTitle + ", deepLink=" + this.deepLink + ", description=" + this.description + ", title=" + this.title + ", headerContent=" + this.headerContent + ", image=" + this.image + ", raBullets=" + this.raBullets + ", dashboardImageUrl=" + this.dashboardImageUrl + ", recommendedActivityType=" + this.recommendedActivityType + ", parkContent=" + this.parkContent + ", itineraryDateOrSelectedDate=" + this.itineraryDateOrSelectedDate + ", isOnboarded=" + this.isOnboarded + ", vqTypeEnum=" + this.vqTypeEnum + ", ellipsesMenuButtonAccessibilityLabel=" + this.ellipsesMenuButtonAccessibilityLabel + ", onRACardTapped=" + this.onRACardTapped + ", onRACardRemoved=" + this.onRACardRemoved + ", analyticsTrackAction=" + this.analyticsTrackAction + ", isParkHopEligible=" + this.isParkHopEligible + ")";
    }

    public /* synthetic */ RecommenderRAContent(String str, String str2, String str3, String str4, HeaderContent headerContent, Map map, Map map2, String str5, String str6, ParkContent parkContent, Date date, boolean z, VQTypeEnum vQTypeEnum, String str7, Function1 function1, Function1 function2, Function2 function3, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, headerContent, map, map2, str5, str6, parkContent, date, z, vQTypeEnum, str7, function1, function2, function3, (i & 131072) != 0 ? false : z2);
    }
}
