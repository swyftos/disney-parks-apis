package com.disney.wdpro.ma.orion.ui.party.change.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsConstants;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fJ\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÂ\u0003J;\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/maps/OrionFlexChangePartyContinueContextMap;", "", "numOfSelectedGuests", "", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "location", "products", "events", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexChangePartyContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String events;

    @NotNull
    private final String location;

    @NotNull
    private final String numOfSelectedGuests;

    @NotNull
    private final String products;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    public OrionFlexChangePartyContinueContextMap(@NotNull String str, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str2, "location");
        Intrinsics.checkNotNullParameter(str3, "products");
        Intrinsics.checkNotNullParameter(str4, "events");
        this.numOfSelectedGuests = str;
        this.searchData = mAAnalyticsSearchData;
        this.location = str2;
        this.products = str3;
        this.events = str4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getNumOfSelectedGuests() {
        return this.numOfSelectedGuests;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getProducts() {
        return this.products;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    public static /* synthetic */ OrionFlexChangePartyContinueContextMap copy$default(OrionFlexChangePartyContinueContextMap orionFlexChangePartyContinueContextMap, String str, MAAnalyticsSearchData mAAnalyticsSearchData, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexChangePartyContinueContextMap.numOfSelectedGuests;
        }
        if ((i & 2) != 0) {
            mAAnalyticsSearchData = orionFlexChangePartyContinueContextMap.searchData;
        }
        if ((i & 4) != 0) {
            str2 = orionFlexChangePartyContinueContextMap.location;
        }
        if ((i & 8) != 0) {
            str3 = orionFlexChangePartyContinueContextMap.products;
        }
        if ((i & 16) != 0) {
            str4 = orionFlexChangePartyContinueContextMap.events;
        }
        String str5 = str4;
        String str6 = str2;
        return orionFlexChangePartyContinueContextMap.copy(str, mAAnalyticsSearchData, str6, str3, str5);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusReserve"), TuplesKt.to("search.partysize", this.numOfSelectedGuests), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchData.getSearchWindow()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchData.getSearchTime()), TuplesKt.to("location", this.location), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_MOD_TYPE, OrionChangePartyAnalyticsConstants.VALUE_MOD_TYPE_CHG_PARTY), TuplesKt.to("&&products", this.products), TuplesKt.to("flow.name", "Genie_Plus_Reservation")});
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final OrionFlexChangePartyContinueContextMap copy(@NotNull String numOfSelectedGuests, @NotNull MAAnalyticsSearchData searchData, @NotNull String location, @NotNull String products, @NotNull String events) {
        Intrinsics.checkNotNullParameter(numOfSelectedGuests, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionFlexChangePartyContinueContextMap(numOfSelectedGuests, searchData, location, products, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexChangePartyContinueContextMap)) {
            return false;
        }
        OrionFlexChangePartyContinueContextMap orionFlexChangePartyContinueContextMap = (OrionFlexChangePartyContinueContextMap) other;
        return Intrinsics.areEqual(this.numOfSelectedGuests, orionFlexChangePartyContinueContextMap.numOfSelectedGuests) && Intrinsics.areEqual(this.searchData, orionFlexChangePartyContinueContextMap.searchData) && Intrinsics.areEqual(this.location, orionFlexChangePartyContinueContextMap.location) && Intrinsics.areEqual(this.products, orionFlexChangePartyContinueContextMap.products) && Intrinsics.areEqual(this.events, orionFlexChangePartyContinueContextMap.events);
    }

    public int hashCode() {
        return (((((((this.numOfSelectedGuests.hashCode() * 31) + this.searchData.hashCode()) * 31) + this.location.hashCode()) * 31) + this.products.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexChangePartyContinueContextMap(numOfSelectedGuests=" + this.numOfSelectedGuests + ", searchData=" + this.searchData + ", location=" + this.location + ", products=" + this.products + ", events=" + this.events + ")";
    }
}
