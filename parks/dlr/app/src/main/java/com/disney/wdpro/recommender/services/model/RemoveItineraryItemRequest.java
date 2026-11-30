package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/RemoveItineraryItemRequest;", "", RecommenderServiceConstants.ITINERARY_ITEM_ID, "", "<init>", "(Ljava/lang/String;)V", "getItineraryItemId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RemoveItineraryItemRequest {

    @NotNull
    private final String itineraryItemId;

    public RemoveItineraryItemRequest(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        this.itineraryItemId = str;
    }

    public static /* synthetic */ RemoveItineraryItemRequest copy$default(RemoveItineraryItemRequest removeItineraryItemRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = removeItineraryItemRequest.itineraryItemId;
        }
        return removeItineraryItemRequest.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItineraryItemId() {
        return this.itineraryItemId;
    }

    @NotNull
    public final RemoveItineraryItemRequest copy(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        return new RemoveItineraryItemRequest(itineraryItemId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RemoveItineraryItemRequest) && Intrinsics.areEqual(this.itineraryItemId, ((RemoveItineraryItemRequest) other).itineraryItemId);
    }

    @NotNull
    public final String getItineraryItemId() {
        return this.itineraryItemId;
    }

    public int hashCode() {
        return this.itineraryItemId.hashCode();
    }

    @NotNull
    public String toString() {
        return "RemoveItineraryItemRequest(itineraryItemId=" + this.itineraryItemId + ")";
    }
}
