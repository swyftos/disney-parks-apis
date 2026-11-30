package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SwapItineraryItemsRequest;", "", "itineraryId", "", RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItineraryId", "()Ljava/lang/String;", "getOldItineraryItemId", "getNewItineraryItemId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SwapItineraryItemsRequest {

    @NotNull
    private final String itineraryId;

    @NotNull
    private final String newItineraryItemId;

    @NotNull
    private final String oldItineraryItemId;

    public SwapItineraryItemsRequest(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "itineraryId");
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID);
        Intrinsics.checkNotNullParameter(str3, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID);
        this.itineraryId = str;
        this.oldItineraryItemId = str2;
        this.newItineraryItemId = str3;
    }

    public static /* synthetic */ SwapItineraryItemsRequest copy$default(SwapItineraryItemsRequest swapItineraryItemsRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = swapItineraryItemsRequest.itineraryId;
        }
        if ((i & 2) != 0) {
            str2 = swapItineraryItemsRequest.oldItineraryItemId;
        }
        if ((i & 4) != 0) {
            str3 = swapItineraryItemsRequest.newItineraryItemId;
        }
        return swapItineraryItemsRequest.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItineraryId() {
        return this.itineraryId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOldItineraryItemId() {
        return this.oldItineraryItemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNewItineraryItemId() {
        return this.newItineraryItemId;
    }

    @NotNull
    public final SwapItineraryItemsRequest copy(@NotNull String itineraryId, @NotNull String oldItineraryItemId, @NotNull String newItineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        Intrinsics.checkNotNullParameter(oldItineraryItemId, RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID);
        Intrinsics.checkNotNullParameter(newItineraryItemId, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID);
        return new SwapItineraryItemsRequest(itineraryId, oldItineraryItemId, newItineraryItemId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwapItineraryItemsRequest)) {
            return false;
        }
        SwapItineraryItemsRequest swapItineraryItemsRequest = (SwapItineraryItemsRequest) other;
        return Intrinsics.areEqual(this.itineraryId, swapItineraryItemsRequest.itineraryId) && Intrinsics.areEqual(this.oldItineraryItemId, swapItineraryItemsRequest.oldItineraryItemId) && Intrinsics.areEqual(this.newItineraryItemId, swapItineraryItemsRequest.newItineraryItemId);
    }

    @NotNull
    public final String getItineraryId() {
        return this.itineraryId;
    }

    @NotNull
    public final String getNewItineraryItemId() {
        return this.newItineraryItemId;
    }

    @NotNull
    public final String getOldItineraryItemId() {
        return this.oldItineraryItemId;
    }

    public int hashCode() {
        return (((this.itineraryId.hashCode() * 31) + this.oldItineraryItemId.hashCode()) * 31) + this.newItineraryItemId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SwapItineraryItemsRequest(itineraryId=" + this.itineraryId + ", oldItineraryItemId=" + this.oldItineraryItemId + ", newItineraryItemId=" + this.newItineraryItemId + ")";
    }
}
