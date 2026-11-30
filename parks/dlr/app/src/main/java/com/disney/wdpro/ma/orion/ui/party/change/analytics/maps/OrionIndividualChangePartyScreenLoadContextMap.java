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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0012J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0019\u001a\u00020\u000bHÂ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÂ\u0003Jm\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/maps/OrionIndividualChangePartyScreenLoadContextMap;", "", "totalPartySize", "", "onBoardingStatus", "oneSourceId", "eligibilityNum", "", "ineligibilityNum", "ineligibilityReason", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "location", "products", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionIndividualChangePartyScreenLoadContextMap {
    public static final int $stable = 8;
    private final int eligibilityNum;

    @NotNull
    private final String events;
    private final int ineligibilityNum;

    @NotNull
    private final String ineligibilityReason;

    @NotNull
    private final String location;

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

    public OrionIndividualChangePartyScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, int i2, @NotNull String str4, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str5, @NotNull String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "totalPartySize");
        Intrinsics.checkNotNullParameter(str2, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str3, "oneSourceId");
        Intrinsics.checkNotNullParameter(str4, "ineligibilityReason");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str5, "location");
        Intrinsics.checkNotNullParameter(str6, "products");
        Intrinsics.checkNotNullParameter(str7, "events");
        this.totalPartySize = str;
        this.onBoardingStatus = str2;
        this.oneSourceId = str3;
        this.eligibilityNum = i;
        this.ineligibilityNum = i2;
        this.ineligibilityReason = str4;
        this.searchData = mAAnalyticsSearchData;
        this.location = str5;
        this.products = str6;
        this.events = str7;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getTotalPartySize() {
        return this.totalPartySize;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getOneSourceId() {
        return this.oneSourceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final int getEligibilityNum() {
        return this.eligibilityNum;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final int getIneligibilityNum() {
        return this.ineligibilityNum;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final String getIneligibilityReason() {
        return this.ineligibilityReason;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    private final String getProducts() {
        return this.products;
    }

    public static /* synthetic */ OrionIndividualChangePartyScreenLoadContextMap copy$default(OrionIndividualChangePartyScreenLoadContextMap orionIndividualChangePartyScreenLoadContextMap, String str, String str2, String str3, int i, int i2, String str4, MAAnalyticsSearchData mAAnalyticsSearchData, String str5, String str6, String str7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = orionIndividualChangePartyScreenLoadContextMap.totalPartySize;
        }
        if ((i3 & 2) != 0) {
            str2 = orionIndividualChangePartyScreenLoadContextMap.onBoardingStatus;
        }
        if ((i3 & 4) != 0) {
            str3 = orionIndividualChangePartyScreenLoadContextMap.oneSourceId;
        }
        if ((i3 & 8) != 0) {
            i = orionIndividualChangePartyScreenLoadContextMap.eligibilityNum;
        }
        if ((i3 & 16) != 0) {
            i2 = orionIndividualChangePartyScreenLoadContextMap.ineligibilityNum;
        }
        if ((i3 & 32) != 0) {
            str4 = orionIndividualChangePartyScreenLoadContextMap.ineligibilityReason;
        }
        if ((i3 & 64) != 0) {
            mAAnalyticsSearchData = orionIndividualChangePartyScreenLoadContextMap.searchData;
        }
        if ((i3 & 128) != 0) {
            str5 = orionIndividualChangePartyScreenLoadContextMap.location;
        }
        if ((i3 & 256) != 0) {
            str6 = orionIndividualChangePartyScreenLoadContextMap.products;
        }
        if ((i3 & 512) != 0) {
            str7 = orionIndividualChangePartyScreenLoadContextMap.events;
        }
        String str8 = str6;
        String str9 = str7;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str10 = str5;
        int i4 = i2;
        String str11 = str4;
        return orionIndividualChangePartyScreenLoadContextMap.copy(str, str2, str3, i, i4, str11, mAAnalyticsSearchData2, str10, str8, str9);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, this.totalPartySize), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, OrionCommonAnalyticsConstants.INSTANCE.getValuePartyEligibility(this.eligibilityNum, this.ineligibilityNum, this.ineligibilityReason)), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchData.getSearchWindow()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("location", this.location), TuplesKt.to("&&products", this.products), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final OrionIndividualChangePartyScreenLoadContextMap copy(@NotNull String totalPartySize, @NotNull String onBoardingStatus, @NotNull String oneSourceId, int eligibilityNum, int ineligibilityNum, @NotNull String ineligibilityReason, @NotNull MAAnalyticsSearchData searchData, @NotNull String location, @NotNull String products, @NotNull String events) {
        Intrinsics.checkNotNullParameter(totalPartySize, "totalPartySize");
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(ineligibilityReason, "ineligibilityReason");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionIndividualChangePartyScreenLoadContextMap(totalPartySize, onBoardingStatus, oneSourceId, eligibilityNum, ineligibilityNum, ineligibilityReason, searchData, location, products, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionIndividualChangePartyScreenLoadContextMap)) {
            return false;
        }
        OrionIndividualChangePartyScreenLoadContextMap orionIndividualChangePartyScreenLoadContextMap = (OrionIndividualChangePartyScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.totalPartySize, orionIndividualChangePartyScreenLoadContextMap.totalPartySize) && Intrinsics.areEqual(this.onBoardingStatus, orionIndividualChangePartyScreenLoadContextMap.onBoardingStatus) && Intrinsics.areEqual(this.oneSourceId, orionIndividualChangePartyScreenLoadContextMap.oneSourceId) && this.eligibilityNum == orionIndividualChangePartyScreenLoadContextMap.eligibilityNum && this.ineligibilityNum == orionIndividualChangePartyScreenLoadContextMap.ineligibilityNum && Intrinsics.areEqual(this.ineligibilityReason, orionIndividualChangePartyScreenLoadContextMap.ineligibilityReason) && Intrinsics.areEqual(this.searchData, orionIndividualChangePartyScreenLoadContextMap.searchData) && Intrinsics.areEqual(this.location, orionIndividualChangePartyScreenLoadContextMap.location) && Intrinsics.areEqual(this.products, orionIndividualChangePartyScreenLoadContextMap.products) && Intrinsics.areEqual(this.events, orionIndividualChangePartyScreenLoadContextMap.events);
    }

    public int hashCode() {
        return (((((((((((((((((this.totalPartySize.hashCode() * 31) + this.onBoardingStatus.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + Integer.hashCode(this.eligibilityNum)) * 31) + Integer.hashCode(this.ineligibilityNum)) * 31) + this.ineligibilityReason.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.location.hashCode()) * 31) + this.products.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionIndividualChangePartyScreenLoadContextMap(totalPartySize=" + this.totalPartySize + ", onBoardingStatus=" + this.onBoardingStatus + ", oneSourceId=" + this.oneSourceId + ", eligibilityNum=" + this.eligibilityNum + ", ineligibilityNum=" + this.ineligibilityNum + ", ineligibilityReason=" + this.ineligibilityReason + ", searchData=" + this.searchData + ", location=" + this.location + ", products=" + this.products + ", events=" + this.events + ")";
    }
}
