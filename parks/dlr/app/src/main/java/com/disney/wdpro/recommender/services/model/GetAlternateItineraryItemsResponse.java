package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetAlternateItineraryItemsResponse;", "", "items", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", "getItems", "()[Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "[Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "equals", "", "other", "hashCode", "", "toString", "", "component1", "copy", "([Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Lcom/disney/wdpro/recommender/services/model/GetAlternateItineraryItemsResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetAlternateItineraryItemsResponse {

    @NotNull
    private final ItineraryItem[] items;

    /* JADX WARN: Multi-variable type inference failed */
    public GetAlternateItineraryItemsResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetAlternateItineraryItemsResponse copy$default(GetAlternateItineraryItemsResponse getAlternateItineraryItemsResponse, ItineraryItem[] itineraryItemArr, int i, Object obj) {
        if ((i & 1) != 0) {
            itineraryItemArr = getAlternateItineraryItemsResponse.items;
        }
        return getAlternateItineraryItemsResponse.copy(itineraryItemArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryItem[] getItems() {
        return this.items;
    }

    @NotNull
    public final GetAlternateItineraryItemsResponse copy(@NotNull ItineraryItem[] items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new GetAlternateItineraryItemsResponse(items);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (!Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetAlternateItineraryItemsResponse))) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetAlternateItineraryItemsResponse");
        return Arrays.equals(this.items, ((GetAlternateItineraryItemsResponse) other).items);
    }

    @NotNull
    public final ItineraryItem[] getItems() {
        return this.items;
    }

    public int hashCode() {
        return o.b(new Object[]{this.items});
    }

    @NotNull
    public String toString() {
        return "{items: " + this.items + "}";
    }

    public GetAlternateItineraryItemsResponse(@NotNull ItineraryItem[] itineraryItemArr) {
        Intrinsics.checkNotNullParameter(itineraryItemArr, "items");
        this.items = itineraryItemArr;
    }

    public /* synthetic */ GetAlternateItineraryItemsResponse(ItineraryItem[] itineraryItemArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ItineraryItem[0] : itineraryItemArr);
    }
}
