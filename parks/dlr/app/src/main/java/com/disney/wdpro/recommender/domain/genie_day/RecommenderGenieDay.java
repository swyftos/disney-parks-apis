package com.disney.wdpro.recommender.domain.genie_day;

import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderDynamicDataKey;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGenieDayDynamicDataValue;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderItineraryAlertIndicator;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.domain.premier_pass_banner.RecommenderPremierPassBannerDisplayData;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0004QRSTBÃ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\r\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010!\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J\u0015\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rHÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rHÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001a0\rHÆ\u0003J\t\u0010F\u001a\u00020\u001cHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001e0\rHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010 HÆ\u0003J\t\u0010I\u001a\u00020\u001cHÆ\u0003Já\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\r2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u001cHÆ\u0001J\u0013\u0010K\u001a\u00020\u001c2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020PHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\r¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010!\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b!\u00107¨\u0006U"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "", RecommenderConstants.ITINERARY_DOCUMENT, "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "geniePlusReminder", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection;", "onboardedPartyData", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedPartyData;", "dynamicData", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderDynamicDataKey;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayDynamicDataValue;", "recommendedActivities", "", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRecommendedActivities;", "bundleBanners", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData;", "premierPassBanners", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;", "itineraryAlerts", "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderItineraryAlertIndicator;", "multivariateData", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMultivariateData;", "geniePlusData", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$GeniePlusData;", "existingItineraryItems", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "vasCallFailed", "", "guests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "bookingFlow", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$BookingFlow;", QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, "<init>", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedPartyData;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMultivariateData;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$GeniePlusData;Ljava/util/List;ZLjava/util/List;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$BookingFlow;Z)V", "getItinerary", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "getGeniePlusReminder", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection;", "getOnboardedPartyData", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedPartyData;", "getDynamicData", "()Ljava/util/Map;", "getRecommendedActivities", "()Ljava/util/List;", "getBundleBanners", "getPremierPassBanners", "getItineraryAlerts", "getMultivariateData", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMultivariateData;", "getGeniePlusData", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$GeniePlusData;", "getExistingItineraryItems", "getVasCallFailed", "()Z", "getGuests", "getBookingFlow", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$BookingFlow;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "", "OnboardedPartyData", "BookingFlow", "OnboardedParty", "GeniePlusData", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderGenieDay {
    public static final int $stable = 8;

    @Nullable
    private final BookingFlow bookingFlow;

    @Nullable
    private final List<RecommenderLLBannerDisplayData> bundleBanners;

    @NotNull
    private final Map<RecommenderDynamicDataKey, RecommenderGenieDayDynamicDataValue> dynamicData;

    @NotNull
    private final List<ItineraryItem> existingItineraryItems;

    @Nullable
    private final GeniePlusData geniePlusData;

    @Nullable
    private final RecommenderGeniePlusPurchaseReminderSection geniePlusReminder;

    @NotNull
    private final List<V3LinkedGuest> guests;
    private final boolean isParkHopEligible;

    @Nullable
    private final RecommenderItinerary itinerary;

    @Nullable
    private final List<RecommenderItineraryAlertIndicator> itineraryAlerts;

    @Nullable
    private final RecommenderMultivariateData multivariateData;

    @NotNull
    private final OnboardedPartyData onboardedPartyData;

    @Nullable
    private final List<RecommenderPremierPassBannerDisplayData> premierPassBanners;

    @Nullable
    private final List<RecommenderRecommendedActivities> recommendedActivities;
    private final boolean vasCallFailed;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$BookingFlow;", "", "<init>", "(Ljava/lang/String;I)V", "LEGACY_FLEX", "PAM_PURCHASE", "PAM_BOOKING", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BookingFlow {
        LEGACY_FLEX,
        PAM_PURCHASE,
        PAM_BOOKING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BookingFlow> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$GeniePlusData;", "", "geniePlusBannerState", "", QueryParametersConstants.QP_GENIE_PLUS_PRICE, "", "hasGeniePlus", "", "geniePlusSalesStartTime", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;)V", "getGeniePlusBannerState", "()Ljava/lang/String;", "getGeniePlusPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHasGeniePlus", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGeniePlusSalesStartTime", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$GeniePlusData;", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GeniePlusData {
        public static final int $stable = 0;

        @NotNull
        private final String geniePlusBannerState;

        @Nullable
        private final Float geniePlusPrice;

        @Nullable
        private final String geniePlusSalesStartTime;

        @Nullable
        private final Boolean hasGeniePlus;

        public GeniePlusData(@NotNull String str, @Nullable Float f, @Nullable Boolean bool, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "geniePlusBannerState");
            this.geniePlusBannerState = str;
            this.geniePlusPrice = f;
            this.hasGeniePlus = bool;
            this.geniePlusSalesStartTime = str2;
        }

        public static /* synthetic */ GeniePlusData copy$default(GeniePlusData geniePlusData, String str, Float f, Boolean bool, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = geniePlusData.geniePlusBannerState;
            }
            if ((i & 2) != 0) {
                f = geniePlusData.geniePlusPrice;
            }
            if ((i & 4) != 0) {
                bool = geniePlusData.hasGeniePlus;
            }
            if ((i & 8) != 0) {
                str2 = geniePlusData.geniePlusSalesStartTime;
            }
            return geniePlusData.copy(str, f, bool, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGeniePlusBannerState() {
            return this.geniePlusBannerState;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float getGeniePlusPrice() {
            return this.geniePlusPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getHasGeniePlus() {
            return this.hasGeniePlus;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getGeniePlusSalesStartTime() {
            return this.geniePlusSalesStartTime;
        }

        @NotNull
        public final GeniePlusData copy(@NotNull String geniePlusBannerState, @Nullable Float geniePlusPrice, @Nullable Boolean hasGeniePlus, @Nullable String geniePlusSalesStartTime) {
            Intrinsics.checkNotNullParameter(geniePlusBannerState, "geniePlusBannerState");
            return new GeniePlusData(geniePlusBannerState, geniePlusPrice, hasGeniePlus, geniePlusSalesStartTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeniePlusData)) {
                return false;
            }
            GeniePlusData geniePlusData = (GeniePlusData) other;
            return Intrinsics.areEqual(this.geniePlusBannerState, geniePlusData.geniePlusBannerState) && Intrinsics.areEqual(this.geniePlusPrice, geniePlusData.geniePlusPrice) && Intrinsics.areEqual(this.hasGeniePlus, geniePlusData.hasGeniePlus) && Intrinsics.areEqual(this.geniePlusSalesStartTime, geniePlusData.geniePlusSalesStartTime);
        }

        @NotNull
        public final String getGeniePlusBannerState() {
            return this.geniePlusBannerState;
        }

        @Nullable
        public final Float getGeniePlusPrice() {
            return this.geniePlusPrice;
        }

        @Nullable
        public final String getGeniePlusSalesStartTime() {
            return this.geniePlusSalesStartTime;
        }

        @Nullable
        public final Boolean getHasGeniePlus() {
            return this.hasGeniePlus;
        }

        public int hashCode() {
            int iHashCode = this.geniePlusBannerState.hashCode() * 31;
            Float f = this.geniePlusPrice;
            int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
            Boolean bool = this.hasGeniePlus;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.geniePlusSalesStartTime;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GeniePlusData(geniePlusBannerState=" + this.geniePlusBannerState + ", geniePlusPrice=" + this.geniePlusPrice + ", hasGeniePlus=" + this.hasGeniePlus + ", geniePlusSalesStartTime=" + this.geniePlusSalesStartTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedParty;", "", "parkId", "", "guests", "", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMinimumGuest;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "getGuests", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnboardedParty {
        public static final int $stable = 8;

        @NotNull
        private final List<RecommenderMinimumGuest> guests;

        @NotNull
        private final String parkId;

        public OnboardedParty(@NotNull String str, @NotNull List<RecommenderMinimumGuest> list) {
            Intrinsics.checkNotNullParameter(str, "parkId");
            Intrinsics.checkNotNullParameter(list, "guests");
            this.parkId = str;
            this.guests = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OnboardedParty copy$default(OnboardedParty onboardedParty, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onboardedParty.parkId;
            }
            if ((i & 2) != 0) {
                list = onboardedParty.guests;
            }
            return onboardedParty.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final List<RecommenderMinimumGuest> component2() {
            return this.guests;
        }

        @NotNull
        public final OnboardedParty copy(@NotNull String parkId, @NotNull List<RecommenderMinimumGuest> guests) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new OnboardedParty(parkId, guests);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnboardedParty)) {
                return false;
            }
            OnboardedParty onboardedParty = (OnboardedParty) other;
            return Intrinsics.areEqual(this.parkId, onboardedParty.parkId) && Intrinsics.areEqual(this.guests, onboardedParty.guests);
        }

        @NotNull
        public final List<RecommenderMinimumGuest> getGuests() {
            return this.guests;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return (this.parkId.hashCode() * 31) + this.guests.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnboardedParty(parkId=" + this.parkId + ", guests=" + this.guests + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedPartyData;", "", "mostRecentOnboardedParty", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedParty;", "earliestOnboardedPartyParkId", "", "hasOnboarded", "", "<init>", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedParty;Ljava/lang/String;Ljava/lang/Boolean;)V", "getMostRecentOnboardedParty", "()Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedParty;", "getEarliestOnboardedPartyParkId", "()Ljava/lang/String;", "getHasOnboarded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedParty;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedPartyData;", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OnboardedPartyData {
        public static final int $stable = 8;

        @Nullable
        private final String earliestOnboardedPartyParkId;

        @Nullable
        private final Boolean hasOnboarded;

        @Nullable
        private final OnboardedParty mostRecentOnboardedParty;

        public OnboardedPartyData(@Nullable OnboardedParty onboardedParty, @Nullable String str, @Nullable Boolean bool) {
            this.mostRecentOnboardedParty = onboardedParty;
            this.earliestOnboardedPartyParkId = str;
            this.hasOnboarded = bool;
        }

        public static /* synthetic */ OnboardedPartyData copy$default(OnboardedPartyData onboardedPartyData, OnboardedParty onboardedParty, String str, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                onboardedParty = onboardedPartyData.mostRecentOnboardedParty;
            }
            if ((i & 2) != 0) {
                str = onboardedPartyData.earliestOnboardedPartyParkId;
            }
            if ((i & 4) != 0) {
                bool = onboardedPartyData.hasOnboarded;
            }
            return onboardedPartyData.copy(onboardedParty, str, bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OnboardedParty getMostRecentOnboardedParty() {
            return this.mostRecentOnboardedParty;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEarliestOnboardedPartyParkId() {
            return this.earliestOnboardedPartyParkId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getHasOnboarded() {
            return this.hasOnboarded;
        }

        @NotNull
        public final OnboardedPartyData copy(@Nullable OnboardedParty mostRecentOnboardedParty, @Nullable String earliestOnboardedPartyParkId, @Nullable Boolean hasOnboarded) {
            return new OnboardedPartyData(mostRecentOnboardedParty, earliestOnboardedPartyParkId, hasOnboarded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnboardedPartyData)) {
                return false;
            }
            OnboardedPartyData onboardedPartyData = (OnboardedPartyData) other;
            return Intrinsics.areEqual(this.mostRecentOnboardedParty, onboardedPartyData.mostRecentOnboardedParty) && Intrinsics.areEqual(this.earliestOnboardedPartyParkId, onboardedPartyData.earliestOnboardedPartyParkId) && Intrinsics.areEqual(this.hasOnboarded, onboardedPartyData.hasOnboarded);
        }

        @Nullable
        public final String getEarliestOnboardedPartyParkId() {
            return this.earliestOnboardedPartyParkId;
        }

        @Nullable
        public final Boolean getHasOnboarded() {
            return this.hasOnboarded;
        }

        @Nullable
        public final OnboardedParty getMostRecentOnboardedParty() {
            return this.mostRecentOnboardedParty;
        }

        public int hashCode() {
            OnboardedParty onboardedParty = this.mostRecentOnboardedParty;
            int iHashCode = (onboardedParty == null ? 0 : onboardedParty.hashCode()) * 31;
            String str = this.earliestOnboardedPartyParkId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.hasOnboarded;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnboardedPartyData(mostRecentOnboardedParty=" + this.mostRecentOnboardedParty + ", earliestOnboardedPartyParkId=" + this.earliestOnboardedPartyParkId + ", hasOnboarded=" + this.hasOnboarded + ")";
        }
    }

    public RecommenderGenieDay(@Nullable RecommenderItinerary recommenderItinerary, @Nullable RecommenderGeniePlusPurchaseReminderSection recommenderGeniePlusPurchaseReminderSection, @NotNull OnboardedPartyData onboardedPartyData, @NotNull Map<RecommenderDynamicDataKey, RecommenderGenieDayDynamicDataValue> map, @Nullable List<RecommenderRecommendedActivities> list, @Nullable List<RecommenderLLBannerDisplayData> list2, @Nullable List<RecommenderPremierPassBannerDisplayData> list3, @Nullable List<RecommenderItineraryAlertIndicator> list4, @Nullable RecommenderMultivariateData recommenderMultivariateData, @Nullable GeniePlusData geniePlusData, @NotNull List<? extends ItineraryItem> list5, boolean z, @NotNull List<V3LinkedGuest> list6, @Nullable BookingFlow bookingFlow, boolean z2) {
        Intrinsics.checkNotNullParameter(onboardedPartyData, "onboardedPartyData");
        Intrinsics.checkNotNullParameter(map, "dynamicData");
        Intrinsics.checkNotNullParameter(list5, "existingItineraryItems");
        Intrinsics.checkNotNullParameter(list6, "guests");
        this.itinerary = recommenderItinerary;
        this.geniePlusReminder = recommenderGeniePlusPurchaseReminderSection;
        this.onboardedPartyData = onboardedPartyData;
        this.dynamicData = map;
        this.recommendedActivities = list;
        this.bundleBanners = list2;
        this.premierPassBanners = list3;
        this.itineraryAlerts = list4;
        this.multivariateData = recommenderMultivariateData;
        this.geniePlusData = geniePlusData;
        this.existingItineraryItems = list5;
        this.vasCallFailed = z;
        this.guests = list6;
        this.bookingFlow = bookingFlow;
        this.isParkHopEligible = z2;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommenderItinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GeniePlusData getGeniePlusData() {
        return this.geniePlusData;
    }

    @NotNull
    public final List<ItineraryItem> component11() {
        return this.existingItineraryItems;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getVasCallFailed() {
        return this.vasCallFailed;
    }

    @NotNull
    public final List<V3LinkedGuest> component13() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final BookingFlow getBookingFlow() {
        return this.bookingFlow;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsParkHopEligible() {
        return this.isParkHopEligible;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecommenderGeniePlusPurchaseReminderSection getGeniePlusReminder() {
        return this.geniePlusReminder;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OnboardedPartyData getOnboardedPartyData() {
        return this.onboardedPartyData;
    }

    @NotNull
    public final Map<RecommenderDynamicDataKey, RecommenderGenieDayDynamicDataValue> component4() {
        return this.dynamicData;
    }

    @Nullable
    public final List<RecommenderRecommendedActivities> component5() {
        return this.recommendedActivities;
    }

    @Nullable
    public final List<RecommenderLLBannerDisplayData> component6() {
        return this.bundleBanners;
    }

    @Nullable
    public final List<RecommenderPremierPassBannerDisplayData> component7() {
        return this.premierPassBanners;
    }

    @Nullable
    public final List<RecommenderItineraryAlertIndicator> component8() {
        return this.itineraryAlerts;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RecommenderMultivariateData getMultivariateData() {
        return this.multivariateData;
    }

    @NotNull
    public final RecommenderGenieDay copy(@Nullable RecommenderItinerary itinerary, @Nullable RecommenderGeniePlusPurchaseReminderSection geniePlusReminder, @NotNull OnboardedPartyData onboardedPartyData, @NotNull Map<RecommenderDynamicDataKey, RecommenderGenieDayDynamicDataValue> dynamicData, @Nullable List<RecommenderRecommendedActivities> recommendedActivities, @Nullable List<RecommenderLLBannerDisplayData> bundleBanners, @Nullable List<RecommenderPremierPassBannerDisplayData> premierPassBanners, @Nullable List<RecommenderItineraryAlertIndicator> itineraryAlerts, @Nullable RecommenderMultivariateData multivariateData, @Nullable GeniePlusData geniePlusData, @NotNull List<? extends ItineraryItem> existingItineraryItems, boolean vasCallFailed, @NotNull List<V3LinkedGuest> guests, @Nullable BookingFlow bookingFlow, boolean isParkHopEligible) {
        Intrinsics.checkNotNullParameter(onboardedPartyData, "onboardedPartyData");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(existingItineraryItems, "existingItineraryItems");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new RecommenderGenieDay(itinerary, geniePlusReminder, onboardedPartyData, dynamicData, recommendedActivities, bundleBanners, premierPassBanners, itineraryAlerts, multivariateData, geniePlusData, existingItineraryItems, vasCallFailed, guests, bookingFlow, isParkHopEligible);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGenieDay)) {
            return false;
        }
        RecommenderGenieDay recommenderGenieDay = (RecommenderGenieDay) other;
        return Intrinsics.areEqual(this.itinerary, recommenderGenieDay.itinerary) && Intrinsics.areEqual(this.geniePlusReminder, recommenderGenieDay.geniePlusReminder) && Intrinsics.areEqual(this.onboardedPartyData, recommenderGenieDay.onboardedPartyData) && Intrinsics.areEqual(this.dynamicData, recommenderGenieDay.dynamicData) && Intrinsics.areEqual(this.recommendedActivities, recommenderGenieDay.recommendedActivities) && Intrinsics.areEqual(this.bundleBanners, recommenderGenieDay.bundleBanners) && Intrinsics.areEqual(this.premierPassBanners, recommenderGenieDay.premierPassBanners) && Intrinsics.areEqual(this.itineraryAlerts, recommenderGenieDay.itineraryAlerts) && Intrinsics.areEqual(this.multivariateData, recommenderGenieDay.multivariateData) && Intrinsics.areEqual(this.geniePlusData, recommenderGenieDay.geniePlusData) && Intrinsics.areEqual(this.existingItineraryItems, recommenderGenieDay.existingItineraryItems) && this.vasCallFailed == recommenderGenieDay.vasCallFailed && Intrinsics.areEqual(this.guests, recommenderGenieDay.guests) && this.bookingFlow == recommenderGenieDay.bookingFlow && this.isParkHopEligible == recommenderGenieDay.isParkHopEligible;
    }

    @Nullable
    public final BookingFlow getBookingFlow() {
        return this.bookingFlow;
    }

    @Nullable
    public final List<RecommenderLLBannerDisplayData> getBundleBanners() {
        return this.bundleBanners;
    }

    @NotNull
    public final Map<RecommenderDynamicDataKey, RecommenderGenieDayDynamicDataValue> getDynamicData() {
        return this.dynamicData;
    }

    @NotNull
    public final List<ItineraryItem> getExistingItineraryItems() {
        return this.existingItineraryItems;
    }

    @Nullable
    public final GeniePlusData getGeniePlusData() {
        return this.geniePlusData;
    }

    @Nullable
    public final RecommenderGeniePlusPurchaseReminderSection getGeniePlusReminder() {
        return this.geniePlusReminder;
    }

    @NotNull
    public final List<V3LinkedGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final RecommenderItinerary getItinerary() {
        return this.itinerary;
    }

    @Nullable
    public final List<RecommenderItineraryAlertIndicator> getItineraryAlerts() {
        return this.itineraryAlerts;
    }

    @Nullable
    public final RecommenderMultivariateData getMultivariateData() {
        return this.multivariateData;
    }

    @NotNull
    public final OnboardedPartyData getOnboardedPartyData() {
        return this.onboardedPartyData;
    }

    @Nullable
    public final List<RecommenderPremierPassBannerDisplayData> getPremierPassBanners() {
        return this.premierPassBanners;
    }

    @Nullable
    public final List<RecommenderRecommendedActivities> getRecommendedActivities() {
        return this.recommendedActivities;
    }

    public final boolean getVasCallFailed() {
        return this.vasCallFailed;
    }

    public int hashCode() {
        RecommenderItinerary recommenderItinerary = this.itinerary;
        int iHashCode = (recommenderItinerary == null ? 0 : recommenderItinerary.hashCode()) * 31;
        RecommenderGeniePlusPurchaseReminderSection recommenderGeniePlusPurchaseReminderSection = this.geniePlusReminder;
        int iHashCode2 = (((((iHashCode + (recommenderGeniePlusPurchaseReminderSection == null ? 0 : recommenderGeniePlusPurchaseReminderSection.hashCode())) * 31) + this.onboardedPartyData.hashCode()) * 31) + this.dynamicData.hashCode()) * 31;
        List<RecommenderRecommendedActivities> list = this.recommendedActivities;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<RecommenderLLBannerDisplayData> list2 = this.bundleBanners;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RecommenderPremierPassBannerDisplayData> list3 = this.premierPassBanners;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<RecommenderItineraryAlertIndicator> list4 = this.itineraryAlerts;
        int iHashCode6 = (iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        RecommenderMultivariateData recommenderMultivariateData = this.multivariateData;
        int iHashCode7 = (iHashCode6 + (recommenderMultivariateData == null ? 0 : recommenderMultivariateData.hashCode())) * 31;
        GeniePlusData geniePlusData = this.geniePlusData;
        int iHashCode8 = (((((((iHashCode7 + (geniePlusData == null ? 0 : geniePlusData.hashCode())) * 31) + this.existingItineraryItems.hashCode()) * 31) + Boolean.hashCode(this.vasCallFailed)) * 31) + this.guests.hashCode()) * 31;
        BookingFlow bookingFlow = this.bookingFlow;
        return ((iHashCode8 + (bookingFlow != null ? bookingFlow.hashCode() : 0)) * 31) + Boolean.hashCode(this.isParkHopEligible);
    }

    public final boolean isParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    public String toString() {
        return "RecommenderGenieDay(itinerary=" + this.itinerary + ", geniePlusReminder=" + this.geniePlusReminder + ", onboardedPartyData=" + this.onboardedPartyData + ", dynamicData=" + this.dynamicData + ", recommendedActivities=" + this.recommendedActivities + ", bundleBanners=" + this.bundleBanners + ", premierPassBanners=" + this.premierPassBanners + ", itineraryAlerts=" + this.itineraryAlerts + ", multivariateData=" + this.multivariateData + ", geniePlusData=" + this.geniePlusData + ", existingItineraryItems=" + this.existingItineraryItems + ", vasCallFailed=" + this.vasCallFailed + ", guests=" + this.guests + ", bookingFlow=" + this.bookingFlow + ", isParkHopEligible=" + this.isParkHopEligible + ")";
    }

    public /* synthetic */ RecommenderGenieDay(RecommenderItinerary recommenderItinerary, RecommenderGeniePlusPurchaseReminderSection recommenderGeniePlusPurchaseReminderSection, OnboardedPartyData onboardedPartyData, Map map, List list, List list2, List list3, List list4, RecommenderMultivariateData recommenderMultivariateData, GeniePlusData geniePlusData, List list5, boolean z, List list6, BookingFlow bookingFlow, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(recommenderItinerary, recommenderGeniePlusPurchaseReminderSection, onboardedPartyData, map, list, list2, list3, list4, recommenderMultivariateData, geniePlusData, list5, z, list6, bookingFlow, (i & 16384) != 0 ? false : z2);
    }
}
