package com.disney.wdpro.ma.orion.ui.party.cancel.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsConstants;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÂ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003JO\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/maps/OrionCancelPartyContinueContextMap;", "", "numOfSelectedGuests", "", "numOfUnselectedGuests", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchWindowMinutes", "location", "products", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCancelPartyContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String events;

    @NotNull
    private final String location;

    @NotNull
    private final String numOfSelectedGuests;

    @NotNull
    private final String numOfUnselectedGuests;

    @NotNull
    private final String products;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String searchWindowMinutes;

    public OrionCancelPartyContinueContextMap(@NotNull String str, @NotNull String str2, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(str2, "numOfUnselectedGuests");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str3, "searchWindowMinutes");
        Intrinsics.checkNotNullParameter(str4, "location");
        Intrinsics.checkNotNullParameter(str5, "products");
        Intrinsics.checkNotNullParameter(str6, "events");
        this.numOfSelectedGuests = str;
        this.numOfUnselectedGuests = str2;
        this.searchData = mAAnalyticsSearchData;
        this.searchWindowMinutes = str3;
        this.location = str4;
        this.products = str5;
        this.events = str6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getNumOfSelectedGuests() {
        return this.numOfSelectedGuests;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getNumOfUnselectedGuests() {
        return this.numOfUnselectedGuests;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getSearchWindowMinutes() {
        return this.searchWindowMinutes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final String getProducts() {
        return this.products;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    public static /* synthetic */ OrionCancelPartyContinueContextMap copy$default(OrionCancelPartyContinueContextMap orionCancelPartyContinueContextMap, String str, String str2, MAAnalyticsSearchData mAAnalyticsSearchData, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionCancelPartyContinueContextMap.numOfSelectedGuests;
        }
        if ((i & 2) != 0) {
            str2 = orionCancelPartyContinueContextMap.numOfUnselectedGuests;
        }
        if ((i & 4) != 0) {
            mAAnalyticsSearchData = orionCancelPartyContinueContextMap.searchData;
        }
        if ((i & 8) != 0) {
            str3 = orionCancelPartyContinueContextMap.searchWindowMinutes;
        }
        if ((i & 16) != 0) {
            str4 = orionCancelPartyContinueContextMap.location;
        }
        if ((i & 32) != 0) {
            str5 = orionCancelPartyContinueContextMap.products;
        }
        if ((i & 64) != 0) {
            str6 = orionCancelPartyContinueContextMap.events;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        return orionCancelPartyContinueContextMap.copy(str, str2, mAAnalyticsSearchData2, str3, str9, str7, str8);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusReserve"), TuplesKt.to("search.partysize", this.numOfUnselectedGuests), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindowMinutes), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("location", this.location), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_MOD_TYPE, OrionCancelPartyAnalyticsConstants.VALUE_MOD_TYPE_CANCEL_PARTY), TuplesKt.to(OrionCancelPartyAnalyticsConstants.KEY_PARTY_REMOVE, this.numOfSelectedGuests), TuplesKt.to("&&products", this.products), TuplesKt.to("&&events", this.events), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
    }

    @NotNull
    public final OrionCancelPartyContinueContextMap copy(@NotNull String numOfSelectedGuests, @NotNull String numOfUnselectedGuests, @NotNull MAAnalyticsSearchData searchData, @NotNull String searchWindowMinutes, @NotNull String location, @NotNull String products, @NotNull String events) {
        Intrinsics.checkNotNullParameter(numOfSelectedGuests, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(numOfUnselectedGuests, "numOfUnselectedGuests");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(searchWindowMinutes, "searchWindowMinutes");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionCancelPartyContinueContextMap(numOfSelectedGuests, numOfUnselectedGuests, searchData, searchWindowMinutes, location, products, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCancelPartyContinueContextMap)) {
            return false;
        }
        OrionCancelPartyContinueContextMap orionCancelPartyContinueContextMap = (OrionCancelPartyContinueContextMap) other;
        return Intrinsics.areEqual(this.numOfSelectedGuests, orionCancelPartyContinueContextMap.numOfSelectedGuests) && Intrinsics.areEqual(this.numOfUnselectedGuests, orionCancelPartyContinueContextMap.numOfUnselectedGuests) && Intrinsics.areEqual(this.searchData, orionCancelPartyContinueContextMap.searchData) && Intrinsics.areEqual(this.searchWindowMinutes, orionCancelPartyContinueContextMap.searchWindowMinutes) && Intrinsics.areEqual(this.location, orionCancelPartyContinueContextMap.location) && Intrinsics.areEqual(this.products, orionCancelPartyContinueContextMap.products) && Intrinsics.areEqual(this.events, orionCancelPartyContinueContextMap.events);
    }

    public int hashCode() {
        return (((((((((((this.numOfSelectedGuests.hashCode() * 31) + this.numOfUnselectedGuests.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.searchWindowMinutes.hashCode()) * 31) + this.location.hashCode()) * 31) + this.products.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCancelPartyContinueContextMap(numOfSelectedGuests=" + this.numOfSelectedGuests + ", numOfUnselectedGuests=" + this.numOfUnselectedGuests + ", searchData=" + this.searchData + ", searchWindowMinutes=" + this.searchWindowMinutes + ", location=" + this.location + ", products=" + this.products + ", events=" + this.events + ")";
    }
}
