package com.disney.wdpro.recommender.core.manager.event;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/event/GetExistingItineraryItemResponse;", "", "existingItem", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itemType", "", "<init>", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;Ljava/lang/String;)V", "getExistingItem", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "getItemType", "()Ljava/lang/String;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetExistingItineraryItemResponse {
    public static final int $stable = 8;

    @Nullable
    private final ItineraryItem existingItem;

    @NotNull
    private final String itemType;

    public GetExistingItineraryItemResponse(@Nullable ItineraryItem itineraryItem, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "itemType");
        this.existingItem = itineraryItem;
        this.itemType = str;
    }

    @Nullable
    public final ItineraryItem getExistingItem() {
        return this.existingItem;
    }

    @NotNull
    public final String getItemType() {
        return this.itemType;
    }
}
