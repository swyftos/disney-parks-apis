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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010J\t\u0010\u0011\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0015\u001a\u00020\tHÂ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003JY\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/maps/OrionGeniePurchaseChangePartyScreenLoadContextMap;", "", "onBoardingStatus", "", "eligibilityNum", "", "ineligibilityNum", "numOfSelectedGuests", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "products", "events", "ineligibleReason", "<init>", "(Ljava/lang/String;IILjava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePurchaseChangePartyScreenLoadContextMap {
    public static final int $stable = 8;
    private final int eligibilityNum;

    @NotNull
    private final String events;
    private final int ineligibilityNum;

    @NotNull
    private final String ineligibleReason;

    @NotNull
    private final String numOfSelectedGuests;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final String products;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    public OrionGeniePurchaseChangePartyScreenLoadContextMap(@NotNull String str, int i, int i2, @NotNull String str2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str2, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str3, "products");
        Intrinsics.checkNotNullParameter(str4, "events");
        Intrinsics.checkNotNullParameter(str5, "ineligibleReason");
        this.onBoardingStatus = str;
        this.eligibilityNum = i;
        this.ineligibilityNum = i2;
        this.numOfSelectedGuests = str2;
        this.searchData = mAAnalyticsSearchData;
        this.products = str3;
        this.events = str4;
        this.ineligibleReason = str5;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final int getEligibilityNum() {
        return this.eligibilityNum;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final int getIneligibilityNum() {
        return this.ineligibilityNum;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getNumOfSelectedGuests() {
        return this.numOfSelectedGuests;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final String getProducts() {
        return this.products;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final String getIneligibleReason() {
        return this.ineligibleReason;
    }

    public static /* synthetic */ OrionGeniePurchaseChangePartyScreenLoadContextMap copy$default(OrionGeniePurchaseChangePartyScreenLoadContextMap orionGeniePurchaseChangePartyScreenLoadContextMap, String str, int i, int i2, String str2, MAAnalyticsSearchData mAAnalyticsSearchData, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = orionGeniePurchaseChangePartyScreenLoadContextMap.onBoardingStatus;
        }
        if ((i3 & 2) != 0) {
            i = orionGeniePurchaseChangePartyScreenLoadContextMap.eligibilityNum;
        }
        if ((i3 & 4) != 0) {
            i2 = orionGeniePurchaseChangePartyScreenLoadContextMap.ineligibilityNum;
        }
        if ((i3 & 8) != 0) {
            str2 = orionGeniePurchaseChangePartyScreenLoadContextMap.numOfSelectedGuests;
        }
        if ((i3 & 16) != 0) {
            mAAnalyticsSearchData = orionGeniePurchaseChangePartyScreenLoadContextMap.searchData;
        }
        if ((i3 & 32) != 0) {
            str3 = orionGeniePurchaseChangePartyScreenLoadContextMap.products;
        }
        if ((i3 & 64) != 0) {
            str4 = orionGeniePurchaseChangePartyScreenLoadContextMap.events;
        }
        if ((i3 & 128) != 0) {
            str5 = orionGeniePurchaseChangePartyScreenLoadContextMap.ineligibleReason;
        }
        String str6 = str4;
        String str7 = str5;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str8 = str3;
        return orionGeniePurchaseChangePartyScreenLoadContextMap.copy(str, i, i2, str2, mAAnalyticsSearchData2, str8, str6, str7);
    }

    @NotNull
    public final Map<String, String> build() {
        String valuePartyEligibility$default = OrionCommonAnalyticsConstants.getValuePartyEligibility$default(OrionCommonAnalyticsConstants.INSTANCE, this.eligibilityNum, this.ineligibilityNum, null, 4, null);
        if (this.ineligibleReason.length() > 0) {
            valuePartyEligibility$default = valuePartyEligibility$default + "," + this.ineligibleReason;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, "Genie Plus"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, valuePartyEligibility$default), TuplesKt.to("store", "Experience"), TuplesKt.to("search.partysize", this.numOfSelectedGuests), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to("&&products", this.products), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final OrionGeniePurchaseChangePartyScreenLoadContextMap copy(@NotNull String onBoardingStatus, int eligibilityNum, int ineligibilityNum, @NotNull String numOfSelectedGuests, @NotNull MAAnalyticsSearchData searchData, @NotNull String products, @NotNull String events, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(numOfSelectedGuests, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        return new OrionGeniePurchaseChangePartyScreenLoadContextMap(onBoardingStatus, eligibilityNum, ineligibilityNum, numOfSelectedGuests, searchData, products, events, ineligibleReason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePurchaseChangePartyScreenLoadContextMap)) {
            return false;
        }
        OrionGeniePurchaseChangePartyScreenLoadContextMap orionGeniePurchaseChangePartyScreenLoadContextMap = (OrionGeniePurchaseChangePartyScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.onBoardingStatus, orionGeniePurchaseChangePartyScreenLoadContextMap.onBoardingStatus) && this.eligibilityNum == orionGeniePurchaseChangePartyScreenLoadContextMap.eligibilityNum && this.ineligibilityNum == orionGeniePurchaseChangePartyScreenLoadContextMap.ineligibilityNum && Intrinsics.areEqual(this.numOfSelectedGuests, orionGeniePurchaseChangePartyScreenLoadContextMap.numOfSelectedGuests) && Intrinsics.areEqual(this.searchData, orionGeniePurchaseChangePartyScreenLoadContextMap.searchData) && Intrinsics.areEqual(this.products, orionGeniePurchaseChangePartyScreenLoadContextMap.products) && Intrinsics.areEqual(this.events, orionGeniePurchaseChangePartyScreenLoadContextMap.events) && Intrinsics.areEqual(this.ineligibleReason, orionGeniePurchaseChangePartyScreenLoadContextMap.ineligibleReason);
    }

    public int hashCode() {
        return (((((((((((((this.onBoardingStatus.hashCode() * 31) + Integer.hashCode(this.eligibilityNum)) * 31) + Integer.hashCode(this.ineligibilityNum)) * 31) + this.numOfSelectedGuests.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.products.hashCode()) * 31) + this.events.hashCode()) * 31) + this.ineligibleReason.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePurchaseChangePartyScreenLoadContextMap(onBoardingStatus=" + this.onBoardingStatus + ", eligibilityNum=" + this.eligibilityNum + ", ineligibilityNum=" + this.ineligibilityNum + ", numOfSelectedGuests=" + this.numOfSelectedGuests + ", searchData=" + this.searchData + ", products=" + this.products + ", events=" + this.events + ", ineligibleReason=" + this.ineligibleReason + ")";
    }
}
