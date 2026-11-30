package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010$\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0012HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u0097\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005HÆ\u0001J\u0013\u0010;\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\bHÖ\u0001J\t\u0010>\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001b¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceVQJoinPressedContextMap;", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "parkName", "partySize", "", "isAvailable", "", "isBooked", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchWindow", "waitTime", "discoverySource", "viewType", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "slist", "productString", "events", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;IZZLcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getPartySize", "()I", "()Z", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getSearchWindow", "getWaitTime", "getDiscoverySource", "getViewType", "()Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "getSlist", "getProductString", "getEvents", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceVQJoinPressedContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String discoverySource;

    @NotNull
    private final String events;

    @NotNull
    private final OrionFacilityInfo facilityInfo;
    private final boolean isAvailable;
    private final boolean isBooked;

    @NotNull
    private final String parkName;
    private final int partySize;

    @NotNull
    private final String productString;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String slist;

    @NotNull
    private final AnalyticsViewType viewType;

    @Nullable
    private final String waitTime;

    public OrionExperienceVQJoinPressedContextMap(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2, int i, boolean z, boolean z2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, @Nullable String str4, @NotNull String str5, @NotNull AnalyticsViewType analyticsViewType, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str3, "searchWindow");
        Intrinsics.checkNotNullParameter(str5, "discoverySource");
        Intrinsics.checkNotNullParameter(analyticsViewType, "viewType");
        Intrinsics.checkNotNullParameter(str6, "slist");
        Intrinsics.checkNotNullParameter(str7, "productString");
        Intrinsics.checkNotNullParameter(str8, "events");
        this.facilityInfo = orionFacilityInfo;
        this.attractionName = str;
        this.parkName = str2;
        this.partySize = i;
        this.isAvailable = z;
        this.isBooked = z2;
        this.searchData = mAAnalyticsSearchData;
        this.searchWindow = str3;
        this.waitTime = str4;
        this.discoverySource = str5;
        this.viewType = analyticsViewType;
        this.slist = str6;
        this.productString = str7;
        this.events = str8;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityInfo.getId()), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_DISCOVERY_SOURCE, this.discoverySource), TuplesKt.to("&&products", this.productString), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to("view.type", this.viewType.getValue()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist)});
        String str = this.waitTime;
        if (str != null) {
            mapMutableMapOf.put(OrionExperienceAnalyticsConstants.KEY_WAIT_TIME, str);
        }
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDiscoverySource() {
        return this.discoverySource;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AnalyticsViewType getViewType() {
        return this.viewType;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsBooked() {
        return this.isBooked;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    @NotNull
    public final OrionExperienceVQJoinPressedContextMap copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull String parkName, int partySize, boolean isAvailable, boolean isBooked, @NotNull MAAnalyticsSearchData searchData, @NotNull String searchWindow, @Nullable String waitTime, @NotNull String discoverySource, @NotNull AnalyticsViewType viewType, @NotNull String slist, @NotNull String productString, @NotNull String events) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(discoverySource, "discoverySource");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(slist, "slist");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionExperienceVQJoinPressedContextMap(facilityInfo, attractionName, parkName, partySize, isAvailable, isBooked, searchData, searchWindow, waitTime, discoverySource, viewType, slist, productString, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceVQJoinPressedContextMap)) {
            return false;
        }
        OrionExperienceVQJoinPressedContextMap orionExperienceVQJoinPressedContextMap = (OrionExperienceVQJoinPressedContextMap) other;
        return Intrinsics.areEqual(this.facilityInfo, orionExperienceVQJoinPressedContextMap.facilityInfo) && Intrinsics.areEqual(this.attractionName, orionExperienceVQJoinPressedContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionExperienceVQJoinPressedContextMap.parkName) && this.partySize == orionExperienceVQJoinPressedContextMap.partySize && this.isAvailable == orionExperienceVQJoinPressedContextMap.isAvailable && this.isBooked == orionExperienceVQJoinPressedContextMap.isBooked && Intrinsics.areEqual(this.searchData, orionExperienceVQJoinPressedContextMap.searchData) && Intrinsics.areEqual(this.searchWindow, orionExperienceVQJoinPressedContextMap.searchWindow) && Intrinsics.areEqual(this.waitTime, orionExperienceVQJoinPressedContextMap.waitTime) && Intrinsics.areEqual(this.discoverySource, orionExperienceVQJoinPressedContextMap.discoverySource) && this.viewType == orionExperienceVQJoinPressedContextMap.viewType && Intrinsics.areEqual(this.slist, orionExperienceVQJoinPressedContextMap.slist) && Intrinsics.areEqual(this.productString, orionExperienceVQJoinPressedContextMap.productString) && Intrinsics.areEqual(this.events, orionExperienceVQJoinPressedContextMap.events);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final String getDiscoverySource() {
        return this.discoverySource;
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    public final AnalyticsViewType getViewType() {
        return this.viewType;
    }

    @Nullable
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isBooked)) * 31) + this.searchData.hashCode()) * 31) + this.searchWindow.hashCode()) * 31;
        String str = this.waitTime;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.discoverySource.hashCode()) * 31) + this.viewType.hashCode()) * 31) + this.slist.hashCode()) * 31) + this.productString.hashCode()) * 31) + this.events.hashCode();
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isBooked() {
        return this.isBooked;
    }

    @NotNull
    public String toString() {
        return "OrionExperienceVQJoinPressedContextMap(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", partySize=" + this.partySize + ", isAvailable=" + this.isAvailable + ", isBooked=" + this.isBooked + ", searchData=" + this.searchData + ", searchWindow=" + this.searchWindow + ", waitTime=" + this.waitTime + ", discoverySource=" + this.discoverySource + ", viewType=" + this.viewType + ", slist=" + this.slist + ", productString=" + this.productString + ", events=" + this.events + ")";
    }
}
