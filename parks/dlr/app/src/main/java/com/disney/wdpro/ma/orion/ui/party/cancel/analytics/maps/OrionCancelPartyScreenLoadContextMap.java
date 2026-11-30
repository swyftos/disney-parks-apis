package com.disney.wdpro.ma.orion.ui.party.cancel.analytics.maps;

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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0014J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001a\u001a\u00020\tHÂ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001f\u001a\u00020\u000fHÂ\u0003J\t\u0010 \u001a\u00020\u000fHÂ\u0003J\u0081\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u000fHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/maps/OrionCancelPartyScreenLoadContextMap;", "", "onBoardingStatus", "", "totalPartySize", "numOfUnselectedGuests", "attractionName", "oneSourceId", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchWindowMinutes", "location", "products", "events", "eligibleNum", "", "inEligibleNum", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCancelPartyScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String attractionName;
    private final int eligibleNum;

    @NotNull
    private final String events;
    private final int inEligibleNum;

    @NotNull
    private final String location;

    @NotNull
    private final String numOfUnselectedGuests;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String products;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String searchWindowMinutes;

    @NotNull
    private final String totalPartySize;

    public OrionCancelPartyScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str2, "totalPartySize");
        Intrinsics.checkNotNullParameter(str3, "numOfUnselectedGuests");
        Intrinsics.checkNotNullParameter(str4, "attractionName");
        Intrinsics.checkNotNullParameter(str5, "oneSourceId");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str6, "searchWindowMinutes");
        Intrinsics.checkNotNullParameter(str7, "location");
        Intrinsics.checkNotNullParameter(str8, "products");
        Intrinsics.checkNotNullParameter(str9, "events");
        this.onBoardingStatus = str;
        this.totalPartySize = str2;
        this.numOfUnselectedGuests = str3;
        this.attractionName = str4;
        this.oneSourceId = str5;
        this.searchData = mAAnalyticsSearchData;
        this.searchWindowMinutes = str6;
        this.location = str7;
        this.products = str8;
        this.events = str9;
        this.eligibleNum = i;
        this.inEligibleNum = i2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    private final int getEligibleNum() {
        return this.eligibleNum;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    private final int getInEligibleNum() {
        return this.inEligibleNum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getTotalPartySize() {
        return this.totalPartySize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getNumOfUnselectedGuests() {
        return this.numOfUnselectedGuests;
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
    private final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final String getSearchWindowMinutes() {
        return this.searchWindowMinutes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    private final String getProducts() {
        return this.products;
    }

    public static /* synthetic */ OrionCancelPartyScreenLoadContextMap copy$default(OrionCancelPartyScreenLoadContextMap orionCancelPartyScreenLoadContextMap, String str, String str2, String str3, String str4, String str5, MAAnalyticsSearchData mAAnalyticsSearchData, String str6, String str7, String str8, String str9, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = orionCancelPartyScreenLoadContextMap.onBoardingStatus;
        }
        if ((i3 & 2) != 0) {
            str2 = orionCancelPartyScreenLoadContextMap.totalPartySize;
        }
        if ((i3 & 4) != 0) {
            str3 = orionCancelPartyScreenLoadContextMap.numOfUnselectedGuests;
        }
        if ((i3 & 8) != 0) {
            str4 = orionCancelPartyScreenLoadContextMap.attractionName;
        }
        if ((i3 & 16) != 0) {
            str5 = orionCancelPartyScreenLoadContextMap.oneSourceId;
        }
        if ((i3 & 32) != 0) {
            mAAnalyticsSearchData = orionCancelPartyScreenLoadContextMap.searchData;
        }
        if ((i3 & 64) != 0) {
            str6 = orionCancelPartyScreenLoadContextMap.searchWindowMinutes;
        }
        if ((i3 & 128) != 0) {
            str7 = orionCancelPartyScreenLoadContextMap.location;
        }
        if ((i3 & 256) != 0) {
            str8 = orionCancelPartyScreenLoadContextMap.products;
        }
        if ((i3 & 512) != 0) {
            str9 = orionCancelPartyScreenLoadContextMap.events;
        }
        if ((i3 & 1024) != 0) {
            i = orionCancelPartyScreenLoadContextMap.eligibleNum;
        }
        if ((i3 & 2048) != 0) {
            i2 = orionCancelPartyScreenLoadContextMap.inEligibleNum;
        }
        int i4 = i;
        int i5 = i2;
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        return orionCancelPartyScreenLoadContextMap.copy(str, str2, str3, str4, str14, mAAnalyticsSearchData2, str12, str13, str10, str11, i4, i5);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, OrionCommonAnalyticsConstants.getValuePartyEligibility$default(OrionCommonAnalyticsConstants.INSTANCE, this.eligibleNum, this.inEligibleNum, null, 4, null)), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindowMinutes), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("location", this.location), TuplesKt.to("search.partysize", this.numOfUnselectedGuests), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, this.totalPartySize), TuplesKt.to("&&products", this.products), TuplesKt.to("&&events", this.events), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
    }

    @NotNull
    public final OrionCancelPartyScreenLoadContextMap copy(@NotNull String onBoardingStatus, @NotNull String totalPartySize, @NotNull String numOfUnselectedGuests, @NotNull String attractionName, @NotNull String oneSourceId, @NotNull MAAnalyticsSearchData searchData, @NotNull String searchWindowMinutes, @NotNull String location, @NotNull String products, @NotNull String events, int eligibleNum, int inEligibleNum) {
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(totalPartySize, "totalPartySize");
        Intrinsics.checkNotNullParameter(numOfUnselectedGuests, "numOfUnselectedGuests");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(searchWindowMinutes, "searchWindowMinutes");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionCancelPartyScreenLoadContextMap(onBoardingStatus, totalPartySize, numOfUnselectedGuests, attractionName, oneSourceId, searchData, searchWindowMinutes, location, products, events, eligibleNum, inEligibleNum);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCancelPartyScreenLoadContextMap)) {
            return false;
        }
        OrionCancelPartyScreenLoadContextMap orionCancelPartyScreenLoadContextMap = (OrionCancelPartyScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.onBoardingStatus, orionCancelPartyScreenLoadContextMap.onBoardingStatus) && Intrinsics.areEqual(this.totalPartySize, orionCancelPartyScreenLoadContextMap.totalPartySize) && Intrinsics.areEqual(this.numOfUnselectedGuests, orionCancelPartyScreenLoadContextMap.numOfUnselectedGuests) && Intrinsics.areEqual(this.attractionName, orionCancelPartyScreenLoadContextMap.attractionName) && Intrinsics.areEqual(this.oneSourceId, orionCancelPartyScreenLoadContextMap.oneSourceId) && Intrinsics.areEqual(this.searchData, orionCancelPartyScreenLoadContextMap.searchData) && Intrinsics.areEqual(this.searchWindowMinutes, orionCancelPartyScreenLoadContextMap.searchWindowMinutes) && Intrinsics.areEqual(this.location, orionCancelPartyScreenLoadContextMap.location) && Intrinsics.areEqual(this.products, orionCancelPartyScreenLoadContextMap.products) && Intrinsics.areEqual(this.events, orionCancelPartyScreenLoadContextMap.events) && this.eligibleNum == orionCancelPartyScreenLoadContextMap.eligibleNum && this.inEligibleNum == orionCancelPartyScreenLoadContextMap.inEligibleNum;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.onBoardingStatus.hashCode() * 31) + this.totalPartySize.hashCode()) * 31) + this.numOfUnselectedGuests.hashCode()) * 31) + this.attractionName.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.searchWindowMinutes.hashCode()) * 31) + this.location.hashCode()) * 31) + this.products.hashCode()) * 31) + this.events.hashCode()) * 31) + Integer.hashCode(this.eligibleNum)) * 31) + Integer.hashCode(this.inEligibleNum);
    }

    @NotNull
    public String toString() {
        return "OrionCancelPartyScreenLoadContextMap(onBoardingStatus=" + this.onBoardingStatus + ", totalPartySize=" + this.totalPartySize + ", numOfUnselectedGuests=" + this.numOfUnselectedGuests + ", attractionName=" + this.attractionName + ", oneSourceId=" + this.oneSourceId + ", searchData=" + this.searchData + ", searchWindowMinutes=" + this.searchWindowMinutes + ", location=" + this.location + ", products=" + this.products + ", events=" + this.events + ", eligibleNum=" + this.eligibleNum + ", inEligibleNum=" + this.inEligibleNum + ")";
    }
}
