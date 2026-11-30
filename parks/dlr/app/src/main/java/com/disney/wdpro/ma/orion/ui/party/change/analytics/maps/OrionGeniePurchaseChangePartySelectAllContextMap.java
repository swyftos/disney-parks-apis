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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tJ\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/maps/OrionGeniePurchaseChangePartySelectAllContextMap;", "", "numOfSelectedGuests", "", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;)V", "build", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePurchaseChangePartySelectAllContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String numOfSelectedGuests;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    public OrionGeniePurchaseChangePartySelectAllContextMap(@NotNull String str, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData) {
        Intrinsics.checkNotNullParameter(str, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        this.numOfSelectedGuests = str;
        this.searchData = mAAnalyticsSearchData;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getNumOfSelectedGuests() {
        return this.numOfSelectedGuests;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    public static /* synthetic */ OrionGeniePurchaseChangePartySelectAllContextMap copy$default(OrionGeniePurchaseChangePartySelectAllContextMap orionGeniePurchaseChangePartySelectAllContextMap, String str, MAAnalyticsSearchData mAAnalyticsSearchData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePurchaseChangePartySelectAllContextMap.numOfSelectedGuests;
        }
        if ((i & 2) != 0) {
            mAAnalyticsSearchData = orionGeniePurchaseChangePartySelectAllContextMap.searchData;
        }
        return orionGeniePurchaseChangePartySelectAllContextMap.copy(str, mAAnalyticsSearchData);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("search.partysize", this.numOfSelectedGuests), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("search.date", this.searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_MOD_TYPE, OrionChangePartyAnalyticsConstants.VALUE_MOD_TYPE_CHG_PARTY), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
    }

    @NotNull
    public final OrionGeniePurchaseChangePartySelectAllContextMap copy(@NotNull String numOfSelectedGuests, @NotNull MAAnalyticsSearchData searchData) {
        Intrinsics.checkNotNullParameter(numOfSelectedGuests, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        return new OrionGeniePurchaseChangePartySelectAllContextMap(numOfSelectedGuests, searchData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePurchaseChangePartySelectAllContextMap)) {
            return false;
        }
        OrionGeniePurchaseChangePartySelectAllContextMap orionGeniePurchaseChangePartySelectAllContextMap = (OrionGeniePurchaseChangePartySelectAllContextMap) other;
        return Intrinsics.areEqual(this.numOfSelectedGuests, orionGeniePurchaseChangePartySelectAllContextMap.numOfSelectedGuests) && Intrinsics.areEqual(this.searchData, orionGeniePurchaseChangePartySelectAllContextMap.searchData);
    }

    public int hashCode() {
        return (this.numOfSelectedGuests.hashCode() * 31) + this.searchData.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePurchaseChangePartySelectAllContextMap(numOfSelectedGuests=" + this.numOfSelectedGuests + ", searchData=" + this.searchData + ")";
    }
}
