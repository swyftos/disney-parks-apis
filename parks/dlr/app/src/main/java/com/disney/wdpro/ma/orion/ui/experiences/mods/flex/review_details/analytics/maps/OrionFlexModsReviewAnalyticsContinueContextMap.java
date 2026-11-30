package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000302J\b\u00103\u001a\u00020\u0003H\u0002J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0013HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003Jµ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0003HÆ\u0001J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001c¨\u0006K"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/maps/OrionFlexModsReviewAnalyticsContinueContextMap;", "", "productId", "", "friendlyExperienceName", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "originalFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "originalPlanData", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "searchDate", "searchTime", "searchWindow", "searchWindowDays", "navData", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "location", "productString", "events", "partyEligibility", "changeDetail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getFriendlyExperienceName", "getEligibleGuests", "()Ljava/util/List;", "getOriginalFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "getOriginalPlanData", "()Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "getStartTime", "()Ljava/time/LocalTime;", "getSearchDate", "getSearchTime", "getSearchWindow", "getSearchWindowDays", "getNavData", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "getLocation", "getProductString", "getEvents", "getPartyEligibility", "getChangeDetail", "build", "", "getLinkType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsReviewAnalyticsContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String changeDetail;

    @NotNull
    private final List<OrionGuestModel> eligibleGuests;

    @Nullable
    private final String events;

    @NotNull
    private final String friendlyExperienceName;

    @NotNull
    private final String location;

    @NotNull
    private final OrionFlexModsReviewDetailsNavData navData;

    @NotNull
    private final OrionFlexModsFacilityInfo originalFacilityInfo;

    @NotNull
    private final MAItinerary.MAEntitlementPlan originalPlanData;

    @NotNull
    private final String partyEligibility;

    @NotNull
    private final String productId;

    @Nullable
    private final String productString;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String searchWindowDays;

    @Nullable
    private final LocalTime startTime;

    public OrionFlexModsReviewAnalyticsContinueContextMap(@NotNull String str, @NotNull String str2, @NotNull List<OrionGuestModel> list, @NotNull OrionFlexModsFacilityInfo orionFlexModsFacilityInfo, @NotNull MAItinerary.MAEntitlementPlan mAEntitlementPlan, @Nullable LocalTime localTime, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData, @NotNull String str7, @Nullable String str8, @Nullable String str9, @NotNull String str10, @NotNull String str11) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "friendlyExperienceName");
        Intrinsics.checkNotNullParameter(list, "eligibleGuests");
        Intrinsics.checkNotNullParameter(orionFlexModsFacilityInfo, "originalFacilityInfo");
        Intrinsics.checkNotNullParameter(mAEntitlementPlan, "originalPlanData");
        Intrinsics.checkNotNullParameter(str3, "searchDate");
        Intrinsics.checkNotNullParameter(str4, "searchTime");
        Intrinsics.checkNotNullParameter(str5, "searchWindow");
        Intrinsics.checkNotNullParameter(str6, "searchWindowDays");
        Intrinsics.checkNotNullParameter(orionFlexModsReviewDetailsNavData, "navData");
        Intrinsics.checkNotNullParameter(str7, "location");
        Intrinsics.checkNotNullParameter(str10, "partyEligibility");
        Intrinsics.checkNotNullParameter(str11, "changeDetail");
        this.productId = str;
        this.friendlyExperienceName = str2;
        this.eligibleGuests = list;
        this.originalFacilityInfo = orionFlexModsFacilityInfo;
        this.originalPlanData = mAEntitlementPlan;
        this.startTime = localTime;
        this.searchDate = str3;
        this.searchTime = str4;
        this.searchWindow = str5;
        this.searchWindowDays = str6;
        this.navData = orionFlexModsReviewDetailsNavData;
        this.location = str7;
        this.productString = str8;
        this.events = str9;
        this.partyEligibility = str10;
        this.changeDetail = str11;
    }

    private final String getLinkType() {
        String strValueOf;
        String strName = this.navData.getModificationType().name();
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = lowerCase.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Intrinsics.checkNotNullExpressionValue(locale, "US");
                strValueOf = CharsKt.titlecase(cCharAt, locale);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            String strSubstring = lowerCase.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            lowerCase = sb.toString();
        }
        return OrionFlexModsReviewDetailsAnalyticsConstants.VALUE_LINK_TYPE + lowerCase;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusModify"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.friendlyExperienceName), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, getLinkType()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.navData.getFacilityInfo().getId()), TuplesKt.to("change.detail", this.changeDetail), TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to("search.date", this.searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to("location", this.location), TuplesKt.to("search.partysize", String.valueOf(this.eligibleGuests.size())), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, this.partyEligibility), TuplesKt.to("flow.name", "Genie_Plus_Modification")});
        if (String.valueOf(this.events).length() > 0) {
            mapMutableMapOf.put("&&events", String.valueOf(this.events));
        }
        if (String.valueOf(this.productString).length() > 0) {
            mapMutableMapOf.put("&&products", String.valueOf(this.productString));
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrionFlexModsReviewDetailsNavData getNavData() {
        return this.navData;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPartyEligibility() {
        return this.partyEligibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getChangeDetail() {
        return this.changeDetail;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFriendlyExperienceName() {
        return this.friendlyExperienceName;
    }

    @NotNull
    public final List<OrionGuestModel> component3() {
        return this.eligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionFlexModsFacilityInfo getOriginalFacilityInfo() {
        return this.originalFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAItinerary.MAEntitlementPlan getOriginalPlanData() {
        return this.originalPlanData;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final OrionFlexModsReviewAnalyticsContinueContextMap copy(@NotNull String productId, @NotNull String friendlyExperienceName, @NotNull List<OrionGuestModel> eligibleGuests, @NotNull OrionFlexModsFacilityInfo originalFacilityInfo, @NotNull MAItinerary.MAEntitlementPlan originalPlanData, @Nullable LocalTime startTime, @NotNull String searchDate, @NotNull String searchTime, @NotNull String searchWindow, @NotNull String searchWindowDays, @NotNull OrionFlexModsReviewDetailsNavData navData, @NotNull String location, @Nullable String productString, @Nullable String events, @NotNull String partyEligibility, @NotNull String changeDetail) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(friendlyExperienceName, "friendlyExperienceName");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(originalFacilityInfo, "originalFacilityInfo");
        Intrinsics.checkNotNullParameter(originalPlanData, "originalPlanData");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(partyEligibility, "partyEligibility");
        Intrinsics.checkNotNullParameter(changeDetail, "changeDetail");
        return new OrionFlexModsReviewAnalyticsContinueContextMap(productId, friendlyExperienceName, eligibleGuests, originalFacilityInfo, originalPlanData, startTime, searchDate, searchTime, searchWindow, searchWindowDays, navData, location, productString, events, partyEligibility, changeDetail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsReviewAnalyticsContinueContextMap)) {
            return false;
        }
        OrionFlexModsReviewAnalyticsContinueContextMap orionFlexModsReviewAnalyticsContinueContextMap = (OrionFlexModsReviewAnalyticsContinueContextMap) other;
        return Intrinsics.areEqual(this.productId, orionFlexModsReviewAnalyticsContinueContextMap.productId) && Intrinsics.areEqual(this.friendlyExperienceName, orionFlexModsReviewAnalyticsContinueContextMap.friendlyExperienceName) && Intrinsics.areEqual(this.eligibleGuests, orionFlexModsReviewAnalyticsContinueContextMap.eligibleGuests) && Intrinsics.areEqual(this.originalFacilityInfo, orionFlexModsReviewAnalyticsContinueContextMap.originalFacilityInfo) && Intrinsics.areEqual(this.originalPlanData, orionFlexModsReviewAnalyticsContinueContextMap.originalPlanData) && Intrinsics.areEqual(this.startTime, orionFlexModsReviewAnalyticsContinueContextMap.startTime) && Intrinsics.areEqual(this.searchDate, orionFlexModsReviewAnalyticsContinueContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionFlexModsReviewAnalyticsContinueContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionFlexModsReviewAnalyticsContinueContextMap.searchWindow) && Intrinsics.areEqual(this.searchWindowDays, orionFlexModsReviewAnalyticsContinueContextMap.searchWindowDays) && Intrinsics.areEqual(this.navData, orionFlexModsReviewAnalyticsContinueContextMap.navData) && Intrinsics.areEqual(this.location, orionFlexModsReviewAnalyticsContinueContextMap.location) && Intrinsics.areEqual(this.productString, orionFlexModsReviewAnalyticsContinueContextMap.productString) && Intrinsics.areEqual(this.events, orionFlexModsReviewAnalyticsContinueContextMap.events) && Intrinsics.areEqual(this.partyEligibility, orionFlexModsReviewAnalyticsContinueContextMap.partyEligibility) && Intrinsics.areEqual(this.changeDetail, orionFlexModsReviewAnalyticsContinueContextMap.changeDetail);
    }

    @NotNull
    public final String getChangeDetail() {
        return this.changeDetail;
    }

    @NotNull
    public final List<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @Nullable
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getFriendlyExperienceName() {
        return this.friendlyExperienceName;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final OrionFlexModsReviewDetailsNavData getNavData() {
        return this.navData;
    }

    @NotNull
    public final OrionFlexModsFacilityInfo getOriginalFacilityInfo() {
        return this.originalFacilityInfo;
    }

    @NotNull
    public final MAItinerary.MAEntitlementPlan getOriginalPlanData() {
        return this.originalPlanData;
    }

    @NotNull
    public final String getPartyEligibility() {
        return this.partyEligibility;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @Nullable
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.productId.hashCode() * 31) + this.friendlyExperienceName.hashCode()) * 31) + this.eligibleGuests.hashCode()) * 31) + this.originalFacilityInfo.hashCode()) * 31) + this.originalPlanData.hashCode()) * 31;
        LocalTime localTime = this.startTime;
        int iHashCode2 = (((((((((((((iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31) + this.searchDate.hashCode()) * 31) + this.searchTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.searchWindowDays.hashCode()) * 31) + this.navData.hashCode()) * 31) + this.location.hashCode()) * 31;
        String str = this.productString;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.events;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.partyEligibility.hashCode()) * 31) + this.changeDetail.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsReviewAnalyticsContinueContextMap(productId=" + this.productId + ", friendlyExperienceName=" + this.friendlyExperienceName + ", eligibleGuests=" + this.eligibleGuests + ", originalFacilityInfo=" + this.originalFacilityInfo + ", originalPlanData=" + this.originalPlanData + ", startTime=" + this.startTime + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", searchWindowDays=" + this.searchWindowDays + ", navData=" + this.navData + ", location=" + this.location + ", productString=" + this.productString + ", events=" + this.events + ", partyEligibility=" + this.partyEligibility + ", changeDetail=" + this.changeDetail + ")";
    }
}
