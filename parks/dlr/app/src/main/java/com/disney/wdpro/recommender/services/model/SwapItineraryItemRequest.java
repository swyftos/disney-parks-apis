package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SwapItineraryItemRequest;", "", RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID, "", RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOldItineraryItemId", "()Ljava/lang/String;", "getNewItineraryItemId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SwapItineraryItemRequest {

    @NotNull
    private final String newItineraryItemId;

    @NotNull
    private final String oldItineraryItemId;

    public SwapItineraryItemRequest(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID);
        this.oldItineraryItemId = str;
        this.newItineraryItemId = str2;
    }

    public static /* synthetic */ SwapItineraryItemRequest copy$default(SwapItineraryItemRequest swapItineraryItemRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = swapItineraryItemRequest.oldItineraryItemId;
        }
        if ((i & 2) != 0) {
            str2 = swapItineraryItemRequest.newItineraryItemId;
        }
        return swapItineraryItemRequest.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOldItineraryItemId() {
        return this.oldItineraryItemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNewItineraryItemId() {
        return this.newItineraryItemId;
    }

    @NotNull
    public final SwapItineraryItemRequest copy(@NotNull String oldItineraryItemId, @NotNull String newItineraryItemId) {
        Intrinsics.checkNotNullParameter(oldItineraryItemId, RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID);
        Intrinsics.checkNotNullParameter(newItineraryItemId, RecommenderServiceConstants.NEW_ITINERARY_ITEM_ID);
        return new SwapItineraryItemRequest(oldItineraryItemId, newItineraryItemId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwapItineraryItemRequest)) {
            return false;
        }
        SwapItineraryItemRequest swapItineraryItemRequest = (SwapItineraryItemRequest) other;
        return Intrinsics.areEqual(this.oldItineraryItemId, swapItineraryItemRequest.oldItineraryItemId) && Intrinsics.areEqual(this.newItineraryItemId, swapItineraryItemRequest.newItineraryItemId);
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
        return (this.oldItineraryItemId.hashCode() * 31) + this.newItineraryItemId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SwapItineraryItemRequest(oldItineraryItemId=" + this.oldItineraryItemId + ", newItineraryItemId=" + this.newItineraryItemId + ")";
    }
}
