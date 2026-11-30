package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.UpdateItineraryItemTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.UpdateItineraryItemEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public interface UpdateItineraryItemInteractor {
    @UIEvent
    UpdateItineraryItemEvent execute(UpdateItineraryItemTransaction updateItineraryItemTransaction);
}
