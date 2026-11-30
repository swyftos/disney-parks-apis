package com.disney.wdpro.ma.orion.ui.party.change.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013J\t\u0010\u0014\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0019\u001a\u00020\tHÂ\u0003J\t\u0010\u001a\u001a\u00020\tHÂ\u0003J\t\u0010\u001b\u001a\u00020\fHÂ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÂ\u0003Jw\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\tHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/maps/OrionGenieFlexChangePartyScreenLoadContextMap;", "", "onBoardingStatus", "", "totalPartySize", "numOfSelectedGuests", "attractionName", "oneSourceId", "eligibilityNum", "", "ineligibilityNum", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "location", "products", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieFlexChangePartyScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;
    private final int eligibilityNum;

    @NotNull
    private final String events;
    private final int ineligibilityNum;

    @NotNull
    private final String location;

    @NotNull
    private final String numOfSelectedGuests;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String products;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String totalPartySize;

    public OrionGenieFlexChangePartyScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, int i2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str2, "totalPartySize");
        Intrinsics.checkNotNullParameter(str3, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(str4, "attractionName");
        Intrinsics.checkNotNullParameter(str5, "oneSourceId");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str6, "location");
        Intrinsics.checkNotNullParameter(str7, "products");
        Intrinsics.checkNotNullParameter(str8, "events");
        this.onBoardingStatus = str;
        this.totalPartySize = str2;
        this.numOfSelectedGuests = str3;
        this.attractionName = str4;
        this.oneSourceId = str5;
        this.eligibilityNum = i;
        this.ineligibilityNum = i2;
        this.searchData = mAAnalyticsSearchData;
        this.location = str6;
        this.products = str7;
        this.events = str8;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final String getProducts() {
        return this.products;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getTotalPartySize() {
        return this.totalPartySize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getNumOfSelectedGuests() {
        return this.numOfSelectedGuests;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getAttractionName() {
        return this.attractionName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getOneSourceId() {
        return this.oneSourceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final int getEligibilityNum() {
        return this.eligibilityNum;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final int getIneligibilityNum() {
        return this.ineligibilityNum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    private final String getLocation() {
        return this.location;
    }

    public static /* synthetic */ OrionGenieFlexChangePartyScreenLoadContextMap copy$default(OrionGenieFlexChangePartyScreenLoadContextMap orionGenieFlexChangePartyScreenLoadContextMap, String str, String str2, String str3, String str4, String str5, int i, int i2, MAAnalyticsSearchData mAAnalyticsSearchData, String str6, String str7, String str8, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = orionGenieFlexChangePartyScreenLoadContextMap.onBoardingStatus;
        }
        if ((i3 & 2) != 0) {
            str2 = orionGenieFlexChangePartyScreenLoadContextMap.totalPartySize;
        }
        if ((i3 & 4) != 0) {
            str3 = orionGenieFlexChangePartyScreenLoadContextMap.numOfSelectedGuests;
        }
        if ((i3 & 8) != 0) {
            str4 = orionGenieFlexChangePartyScreenLoadContextMap.attractionName;
        }
        if ((i3 & 16) != 0) {
            str5 = orionGenieFlexChangePartyScreenLoadContextMap.oneSourceId;
        }
        if ((i3 & 32) != 0) {
            i = orionGenieFlexChangePartyScreenLoadContextMap.eligibilityNum;
        }
        if ((i3 & 64) != 0) {
            i2 = orionGenieFlexChangePartyScreenLoadContextMap.ineligibilityNum;
        }
        if ((i3 & 128) != 0) {
            mAAnalyticsSearchData = orionGenieFlexChangePartyScreenLoadContextMap.searchData;
        }
        if ((i3 & 256) != 0) {
            str6 = orionGenieFlexChangePartyScreenLoadContextMap.location;
        }
        if ((i3 & 512) != 0) {
            str7 = orionGenieFlexChangePartyScreenLoadContextMap.products;
        }
        if ((i3 & 1024) != 0) {
            str8 = orionGenieFlexChangePartyScreenLoadContextMap.events;
        }
        String str9 = str7;
        String str10 = str8;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str11 = str6;
        int i4 = i;
        int i5 = i2;
        String str12 = str5;
        String str13 = str3;
        return orionGenieFlexChangePartyScreenLoadContextMap.copy(str, str2, str13, str4, str12, i4, i5, mAAnalyticsSearchData2, str11, str9, str10);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, OrionCommonAnalyticsConstants.getValuePartyEligibility$default(OrionCommonAnalyticsConstants.INSTANCE, this.eligibilityNum, this.ineligibilityNum, null, 4, null)), TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchData.getSearchWindow()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("location", this.location), TuplesKt.to("search.partysize", this.numOfSelectedGuests), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, this.totalPartySize), TuplesKt.to("&&products", this.products), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final OrionGenieFlexChangePartyScreenLoadContextMap copy(@NotNull String onBoardingStatus, @NotNull String totalPartySize, @NotNull String numOfSelectedGuests, @NotNull String attractionName, @NotNull String oneSourceId, int eligibilityNum, int ineligibilityNum, @NotNull MAAnalyticsSearchData searchData, @NotNull String location, @NotNull String products, @NotNull String events) {
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(totalPartySize, "totalPartySize");
        Intrinsics.checkNotNullParameter(numOfSelectedGuests, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionGenieFlexChangePartyScreenLoadContextMap(onBoardingStatus, totalPartySize, numOfSelectedGuests, attractionName, oneSourceId, eligibilityNum, ineligibilityNum, searchData, location, products, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieFlexChangePartyScreenLoadContextMap)) {
            return false;
        }
        OrionGenieFlexChangePartyScreenLoadContextMap orionGenieFlexChangePartyScreenLoadContextMap = (OrionGenieFlexChangePartyScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.onBoardingStatus, orionGenieFlexChangePartyScreenLoadContextMap.onBoardingStatus) && Intrinsics.areEqual(this.totalPartySize, orionGenieFlexChangePartyScreenLoadContextMap.totalPartySize) && Intrinsics.areEqual(this.numOfSelectedGuests, orionGenieFlexChangePartyScreenLoadContextMap.numOfSelectedGuests) && Intrinsics.areEqual(this.attractionName, orionGenieFlexChangePartyScreenLoadContextMap.attractionName) && Intrinsics.areEqual(this.oneSourceId, orionGenieFlexChangePartyScreenLoadContextMap.oneSourceId) && this.eligibilityNum == orionGenieFlexChangePartyScreenLoadContextMap.eligibilityNum && this.ineligibilityNum == orionGenieFlexChangePartyScreenLoadContextMap.ineligibilityNum && Intrinsics.areEqual(this.searchData, orionGenieFlexChangePartyScreenLoadContextMap.searchData) && Intrinsics.areEqual(this.location, orionGenieFlexChangePartyScreenLoadContextMap.location) && Intrinsics.areEqual(this.products, orionGenieFlexChangePartyScreenLoadContextMap.products) && Intrinsics.areEqual(this.events, orionGenieFlexChangePartyScreenLoadContextMap.events);
    }

    public int hashCode() {
        return (((((((((((((((((((this.onBoardingStatus.hashCode() * 31) + this.totalPartySize.hashCode()) * 31) + this.numOfSelectedGuests.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + Integer.hashCode(this.eligibilityNum)) * 31) + Integer.hashCode(this.ineligibilityNum)) * 31) + this.searchData.hashCode()) * 31) + this.location.hashCode()) * 31) + this.products.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieFlexChangePartyScreenLoadContextMap(onBoardingStatus=" + this.onBoardingStatus + ", totalPartySize=" + this.totalPartySize + ", numOfSelectedGuests=" + this.numOfSelectedGuests + ", attractionName=" + this.attractionName + ", oneSourceId=" + this.oneSourceId + ", eligibilityNum=" + this.eligibilityNum + ", ineligibilityNum=" + this.ineligibilityNum + ", searchData=" + this.searchData + ", location=" + this.location + ", products=" + this.products + ", events=" + this.events + ")";
    }
}
