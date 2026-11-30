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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bJ\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0005HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/maps/OrionGeniePurchaseChangePartyContinueContextMap;", "", "numOfSelectedGuests", "", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "products", "events", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePurchaseChangePartyContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String events;

    @NotNull
    private final String numOfSelectedGuests;

    @NotNull
    private final String products;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    public OrionGeniePurchaseChangePartyContinueContextMap(@NotNull String str, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str2, "products");
        Intrinsics.checkNotNullParameter(str3, "events");
        this.numOfSelectedGuests = str;
        this.searchData = mAAnalyticsSearchData;
        this.products = str2;
        this.events = str3;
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
    private final String getProducts() {
        return this.products;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    public static /* synthetic */ OrionGeniePurchaseChangePartyContinueContextMap copy$default(OrionGeniePurchaseChangePartyContinueContextMap orionGeniePurchaseChangePartyContinueContextMap, String str, MAAnalyticsSearchData mAAnalyticsSearchData, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePurchaseChangePartyContinueContextMap.numOfSelectedGuests;
        }
        if ((i & 2) != 0) {
            mAAnalyticsSearchData = orionGeniePurchaseChangePartyContinueContextMap.searchData;
        }
        if ((i & 4) != 0) {
            str2 = orionGeniePurchaseChangePartyContinueContextMap.products;
        }
        if ((i & 8) != 0) {
            str3 = orionGeniePurchaseChangePartyContinueContextMap.events;
        }
        return orionGeniePurchaseChangePartyContinueContextMap.copy(str, mAAnalyticsSearchData, str2, str3);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("search.partysize", this.numOfSelectedGuests), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_MOD_TYPE, OrionChangePartyAnalyticsConstants.VALUE_MOD_TYPE_CHG_PARTY), TuplesKt.to("&&products", this.products), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (this.events.length() > 0) {
            mapMutableMapOf.put("&&events", this.events);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final OrionGeniePurchaseChangePartyContinueContextMap copy(@NotNull String numOfSelectedGuests, @NotNull MAAnalyticsSearchData searchData, @NotNull String products, @NotNull String events) {
        Intrinsics.checkNotNullParameter(numOfSelectedGuests, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        return new OrionGeniePurchaseChangePartyContinueContextMap(numOfSelectedGuests, searchData, products, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePurchaseChangePartyContinueContextMap)) {
            return false;
        }
        OrionGeniePurchaseChangePartyContinueContextMap orionGeniePurchaseChangePartyContinueContextMap = (OrionGeniePurchaseChangePartyContinueContextMap) other;
        return Intrinsics.areEqual(this.numOfSelectedGuests, orionGeniePurchaseChangePartyContinueContextMap.numOfSelectedGuests) && Intrinsics.areEqual(this.searchData, orionGeniePurchaseChangePartyContinueContextMap.searchData) && Intrinsics.areEqual(this.products, orionGeniePurchaseChangePartyContinueContextMap.products) && Intrinsics.areEqual(this.events, orionGeniePurchaseChangePartyContinueContextMap.events);
    }

    public int hashCode() {
        return (((((this.numOfSelectedGuests.hashCode() * 31) + this.searchData.hashCode()) * 31) + this.products.hashCode()) * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePurchaseChangePartyContinueContextMap(numOfSelectedGuests=" + this.numOfSelectedGuests + ", searchData=" + this.searchData + ", products=" + this.products + ", events=" + this.events + ")";
    }
}
