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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010$\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050%J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\u0081\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u000bHÆ\u0001J\u0013\u00103\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u000eHÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u001d¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceGenieTileCtaPressedContextMap;", "", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "parkName", "analyticsSearchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchWindow", "isBooked", "", "viewType", "guestsSize", "", "slist", "productString", "events", "isReturnTimeDisplayed", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getAnalyticsSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getSearchWindow", "()Z", "getViewType", "getGuestsSize", "()I", "getSlist", "getProductString", "getEvents", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceGenieTileCtaPressedContextMap {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchData analyticsSearchData;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String events;

    @NotNull
    private final OrionFacilityInfo facilityInfo;
    private final int guestsSize;
    private final boolean isBooked;
    private final boolean isReturnTimeDisplayed;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productString;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String slist;

    @NotNull
    private final String viewType;

    public OrionExperienceGenieTileCtaPressedContextMap(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, boolean z, @NotNull String str4, int i, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z2) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "analyticsSearchData");
        Intrinsics.checkNotNullParameter(str3, "searchWindow");
        Intrinsics.checkNotNullParameter(str4, "viewType");
        Intrinsics.checkNotNullParameter(str5, "slist");
        Intrinsics.checkNotNullParameter(str6, "productString");
        Intrinsics.checkNotNullParameter(str7, "events");
        this.facilityInfo = orionFacilityInfo;
        this.attractionName = str;
        this.parkName = str2;
        this.analyticsSearchData = mAAnalyticsSearchData;
        this.searchWindow = str3;
        this.isBooked = z;
        this.viewType = str4;
        this.guestsSize = i;
        this.slist = str5;
        this.productString = str6;
        this.events = str7;
        this.isReturnTimeDisplayed = z2;
    }

    public static /* synthetic */ OrionExperienceGenieTileCtaPressedContextMap copy$default(OrionExperienceGenieTileCtaPressedContextMap orionExperienceGenieTileCtaPressedContextMap, OrionFacilityInfo orionFacilityInfo, String str, String str2, MAAnalyticsSearchData mAAnalyticsSearchData, String str3, boolean z, String str4, int i, String str5, String str6, String str7, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            orionFacilityInfo = orionExperienceGenieTileCtaPressedContextMap.facilityInfo;
        }
        if ((i2 & 2) != 0) {
            str = orionExperienceGenieTileCtaPressedContextMap.attractionName;
        }
        if ((i2 & 4) != 0) {
            str2 = orionExperienceGenieTileCtaPressedContextMap.parkName;
        }
        if ((i2 & 8) != 0) {
            mAAnalyticsSearchData = orionExperienceGenieTileCtaPressedContextMap.analyticsSearchData;
        }
        if ((i2 & 16) != 0) {
            str3 = orionExperienceGenieTileCtaPressedContextMap.searchWindow;
        }
        if ((i2 & 32) != 0) {
            z = orionExperienceGenieTileCtaPressedContextMap.isBooked;
        }
        if ((i2 & 64) != 0) {
            str4 = orionExperienceGenieTileCtaPressedContextMap.viewType;
        }
        if ((i2 & 128) != 0) {
            i = orionExperienceGenieTileCtaPressedContextMap.guestsSize;
        }
        if ((i2 & 256) != 0) {
            str5 = orionExperienceGenieTileCtaPressedContextMap.slist;
        }
        if ((i2 & 512) != 0) {
            str6 = orionExperienceGenieTileCtaPressedContextMap.productString;
        }
        if ((i2 & 1024) != 0) {
            str7 = orionExperienceGenieTileCtaPressedContextMap.events;
        }
        if ((i2 & 2048) != 0) {
            z2 = orionExperienceGenieTileCtaPressedContextMap.isReturnTimeDisplayed;
        }
        String str8 = str7;
        boolean z3 = z2;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        int i3 = i;
        String str12 = str3;
        boolean z4 = z;
        return orionExperienceGenieTileCtaPressedContextMap.copy(orionFacilityInfo, str, str2, mAAnalyticsSearchData, str12, z4, str11, i3, str9, str10, str8, z3);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.analyticsSearchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.facilityInfo.getId()), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_DISCOVERY_SOURCE, "TipBoard"), TuplesKt.to("view.type", this.viewType), TuplesKt.to("&&products", this.productString), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to("&&events", this.events), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist)});
        if (this.isReturnTimeDisplayed) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.analyticsSearchData.getSearchTime());
            mapMutableMapOf.put("search.windowdays", this.analyticsSearchData.getSearchWindowDays());
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow);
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
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsReturnTimeDisplayed() {
        return this.isReturnTimeDisplayed;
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
    public final MAAnalyticsSearchData getAnalyticsSearchData() {
        return this.analyticsSearchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsBooked() {
        return this.isBooked;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getGuestsSize() {
        return this.guestsSize;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSlist() {
        return this.slist;
    }

    @NotNull
    public final OrionExperienceGenieTileCtaPressedContextMap copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull String parkName, @NotNull MAAnalyticsSearchData analyticsSearchData, @NotNull String searchWindow, boolean isBooked, @NotNull String viewType, int guestsSize, @NotNull String slist, @NotNull String productString, @NotNull String events, boolean isReturnTimeDisplayed) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(analyticsSearchData, "analyticsSearchData");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(slist, "slist");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionExperienceGenieTileCtaPressedContextMap(facilityInfo, attractionName, parkName, analyticsSearchData, searchWindow, isBooked, viewType, guestsSize, slist, productString, events, isReturnTimeDisplayed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceGenieTileCtaPressedContextMap)) {
            return false;
        }
        OrionExperienceGenieTileCtaPressedContextMap orionExperienceGenieTileCtaPressedContextMap = (OrionExperienceGenieTileCtaPressedContextMap) other;
        return Intrinsics.areEqual(this.facilityInfo, orionExperienceGenieTileCtaPressedContextMap.facilityInfo) && Intrinsics.areEqual(this.attractionName, orionExperienceGenieTileCtaPressedContextMap.attractionName) && Intrinsics.areEqual(this.parkName, orionExperienceGenieTileCtaPressedContextMap.parkName) && Intrinsics.areEqual(this.analyticsSearchData, orionExperienceGenieTileCtaPressedContextMap.analyticsSearchData) && Intrinsics.areEqual(this.searchWindow, orionExperienceGenieTileCtaPressedContextMap.searchWindow) && this.isBooked == orionExperienceGenieTileCtaPressedContextMap.isBooked && Intrinsics.areEqual(this.viewType, orionExperienceGenieTileCtaPressedContextMap.viewType) && this.guestsSize == orionExperienceGenieTileCtaPressedContextMap.guestsSize && Intrinsics.areEqual(this.slist, orionExperienceGenieTileCtaPressedContextMap.slist) && Intrinsics.areEqual(this.productString, orionExperienceGenieTileCtaPressedContextMap.productString) && Intrinsics.areEqual(this.events, orionExperienceGenieTileCtaPressedContextMap.events) && this.isReturnTimeDisplayed == orionExperienceGenieTileCtaPressedContextMap.isReturnTimeDisplayed;
    }

    @NotNull
    public final MAAnalyticsSearchData getAnalyticsSearchData() {
        return this.analyticsSearchData;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    public final int getGuestsSize() {
        return this.guestsSize;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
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

    public int hashCode() {
        return (((((((((((((((((((((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.analyticsSearchData.hashCode()) * 31) + this.searchWindow.hashCode()) * 31) + Boolean.hashCode(this.isBooked)) * 31) + this.viewType.hashCode()) * 31) + Integer.hashCode(this.guestsSize)) * 31) + this.slist.hashCode()) * 31) + this.productString.hashCode()) * 31) + this.events.hashCode()) * 31) + Boolean.hashCode(this.isReturnTimeDisplayed);
    }

    public final boolean isBooked() {
        return this.isBooked;
    }

    public final boolean isReturnTimeDisplayed() {
        return this.isReturnTimeDisplayed;
    }

    @NotNull
    public String toString() {
        return "OrionExperienceGenieTileCtaPressedContextMap(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", analyticsSearchData=" + this.analyticsSearchData + ", searchWindow=" + this.searchWindow + ", isBooked=" + this.isBooked + ", viewType=" + this.viewType + ", guestsSize=" + this.guestsSize + ", slist=" + this.slist + ", productString=" + this.productString + ", events=" + this.events + ", isReturnTimeDisplayed=" + this.isReturnTimeDisplayed + ")";
    }
}
