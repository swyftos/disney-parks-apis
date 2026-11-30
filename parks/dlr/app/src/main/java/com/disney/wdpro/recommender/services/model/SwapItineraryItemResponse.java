package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SwapItineraryItemResponse;", "", "items", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", "getItems", "()[Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "[Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "component1", "copy", "([Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Lcom/disney/wdpro/recommender/services/model/SwapItineraryItemResponse;", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SwapItineraryItemResponse {

    @NotNull
    private final ItineraryItem[] items;

    public SwapItineraryItemResponse(@NotNull ItineraryItem[] itineraryItemArr) {
        Intrinsics.checkNotNullParameter(itineraryItemArr, "items");
        this.items = itineraryItemArr;
    }

    public static /* synthetic */ SwapItineraryItemResponse copy$default(SwapItineraryItemResponse swapItineraryItemResponse, ItineraryItem[] itineraryItemArr, int i, Object obj) {
        if ((i & 1) != 0) {
            itineraryItemArr = swapItineraryItemResponse.items;
        }
        return swapItineraryItemResponse.copy(itineraryItemArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryItem[] getItems() {
        return this.items;
    }

    @NotNull
    public final SwapItineraryItemResponse copy(@NotNull ItineraryItem[] items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new SwapItineraryItemResponse(items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SwapItineraryItemResponse) && Intrinsics.areEqual(this.items, ((SwapItineraryItemResponse) other).items);
    }

    @NotNull
    public final ItineraryItem[] getItems() {
        return this.items;
    }

    public int hashCode() {
        return Arrays.hashCode(this.items);
    }

    @NotNull
    public String toString() {
        return "SwapItineraryItemResponse(items=" + Arrays.toString(this.items) + ")";
    }
}
