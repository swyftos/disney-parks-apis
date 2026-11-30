package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050%J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u0081\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\rHÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceStandByViewDetailsPressedContextMap;", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "parkName", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "waitTime", "searchWindow", "discoverySource", "partySize", "", "slist", "viewType", "productString", "events", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getWaitTime", "getSearchWindow", "getDiscoverySource", "getPartySize", "()I", "getSlist", "getViewType", "getProductString", "getEvents", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceStandByViewDetailsPressedContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String discoverySource;

    @NotNull
    private final String events;

    @NotNull
    private final OrionFacilityInfo facilityInfo;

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
    private final String viewType;

    @NotNull
    private final String waitTime;

    public OrionExperienceStandByViewDetailsPressedContextMap(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str3, "waitTime");
        Intrinsics.checkNotNullParameter(str4, "searchWindow");
        Intrinsics.checkNotNullParameter(str5, "discoverySource");
        Intrinsics.checkNotNullParameter(str6, "slist");
        Intrinsics.checkNotNullParameter(str7, "viewType");
        Intrinsics.checkNotNullParameter(str8, "productString");
        Intrinsics.checkNotNullParameter(str9, "events");
        this.facilityInfo = orionFacilityInfo;
        this.attractionName = str;
        this.parkName = str2;
        this.searchData = mAAnalyticsSearchData;
        this.waitTime = str3;
        this.searchWindow = str4;
        this.discoverySource = str5;
        this.partySize = i;
        this.slist = str6;
        this.viewType = str7;
        this.productString = str8;
        this.events = str9;
    }

    public static /* synthetic */ OrionExperienceStandByViewDetailsPressedContextMap copy$default(OrionExperienceStandByViewDetailsPressedContextMap orionExperienceStandByViewDetailsPressedContextMap, OrionFacilityInfo orionFacilityInfo, String str, String str2, MAAnalyticsSearchData mAAnalyticsSearchData, String str3, String str4, String str5, int i, String str6, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            orionFacilityInfo = orionExperienceStandByViewDetailsPressedContextMap.facilityInfo;
        }
        if ((i2 & 2) != 0) {
            str = orionExperienceStandByViewDetailsPressedContextMap.attractionName;
        }
        if ((i2 & 4) != 0) {
            str2 = orionExperienceStandByViewDetailsPressedContextMap.parkName;
        }
        if ((i2 & 8) != 0) {
            mAAnalyticsSearchData = orionExperienceStandByViewDetailsPressedContextMap.searchData;
        }
        if ((i2 & 16) != 0) {
            str3 = orionExperienceStandByViewDetailsPressedContextMap.waitTime;
        }
        if ((i2 & 32) != 0) {
            str4 = orionExperienceStandByViewDetailsPressedContextMap.searchWindow;
        }
        if ((i2 & 64) != 0) {
            str5 = orionExperienceStandByViewDetailsPressedContextMap.discoverySource;
        }
        if ((i2 & 128) != 0) {
            i = orionExperienceStandByViewDetailsPressedContextMap.partySize;
        }
        if ((i2 & 256) != 0) {
            str6 = orionExperienceStandByViewDetailsPressedContextMap.slist;
        }
        if ((i2 & 512) != 0) {
            str7 = orionExperienceStandByViewDetailsPressedContextMap.viewType;
        }
        if ((i2 & 1024) != 0) {
            str8 = orionExperienceStandByViewDetailsPressedContextMap.productString;
        }
        if ((i2 & 2048) != 0) {
            str9 = orionExperienceStandByViewDetailsPressedContextMap.events;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        int i3 = i;
        String str15 = str3;
        String str16 = str4;
        return orionExperienceStandByViewDetailsPressedContextMap.copy(orionFacilityInfo, str, str2, mAAnalyticsSearchData, str15, str16, str14, i3, str12, str13, str10, str11);
    }

    @NotNull
    public final Map<String, String> build() {
        String str;
        if (this.waitTime.length() > 0) {
            str = this.waitTime + " Minutes";
        } else {
            str = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_WAIT_TIME, str), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityInfo.getId()), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_DISCOVERY_SOURCE, this.discoverySource), TuplesKt.to("&&products", this.productString), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to("view.type", this.viewType), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_SIZE, String.valueOf(this.partySize))});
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
    public final String getViewType() {
        return this.viewType;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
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

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWaitTime() {
        return this.waitTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDiscoverySource() {
        return this.discoverySource;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    public final OrionExperienceStandByViewDetailsPressedContextMap copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull String parkName, @NotNull MAAnalyticsSearchData searchData, @NotNull String waitTime, @NotNull String searchWindow, @NotNull String discoverySource, int partySize, @NotNull String slist, @NotNull String viewType, @NotNull String productString, @NotNull String events) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(discoverySource, "discoverySource");
        Intrinsics.checkNotNullParameter(slist, "slist");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionExperienceStandByViewDetailsPressedContextMap(facilityInfo, attractionName, parkName, searchData, waitTime, searchWindow, discoverySource, partySize, slist, viewType, productString, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceStandByViewDetailsPressedContextMap)) {
            return false;
        }
        OrionExperienceStandByViewDetailsPressedContextMap orionExperienceStandByViewDetailsPressedContextMap = (OrionExperienceStandByViewDetailsPressedContextMap) other;
        return Intrinsics.areEqual(this.facilityInfo, orionExperienceStandByViewDetailsPressedContextMap.facilityInfo) && Intrinsics.areEqual(this.attractionName, orionExperienceStandByViewDetailsPressedContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionExperienceStandByViewDetailsPressedContextMap.parkName) && Intrinsics.areEqual(this.searchData, orionExperienceStandByViewDetailsPressedContextMap.searchData) && Intrinsics.areEqual(this.waitTime, orionExperienceStandByViewDetailsPressedContextMap.waitTime) && Intrinsics.areEqual(this.searchWindow, orionExperienceStandByViewDetailsPressedContextMap.searchWindow) && Intrinsics.areEqual(this.discoverySource, orionExperienceStandByViewDetailsPressedContextMap.discoverySource) && this.partySize == orionExperienceStandByViewDetailsPressedContextMap.partySize && Intrinsics.areEqual(this.slist, orionExperienceStandByViewDetailsPressedContextMap.slist) && Intrinsics.areEqual(this.viewType, orionExperienceStandByViewDetailsPressedContextMap.viewType) && Intrinsics.areEqual(this.productString, orionExperienceStandByViewDetailsPressedContextMap.productString) && Intrinsics.areEqual(this.events, orionExperienceStandByViewDetailsPressedContextMap.events);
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
    public final String getViewType() {
        return this.viewType;
    }

    @NotNull
    public final String getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.waitTime.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + this.discoverySource.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.slist.hashCode()) * 31) + this.viewType.hashCode()) * 31) + this.productString.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionExperienceStandByViewDetailsPressedContextMap(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", searchData=" + this.searchData + ", waitTime=" + this.waitTime + ", searchWindow=" + this.searchWindow + ", discoverySource=" + this.discoverySource + ", partySize=" + this.partySize + ", slist=" + this.slist + ", viewType=" + this.viewType + ", productString=" + this.productString + ", events=" + this.events + ")";
    }
}
