package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.DeleteItineraryItemsTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.DeleteItineraryItemsEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;

/* JADX INFO: loaded from: classes5.dex */
public interface DeleteItineraryItemsInteractor {
    @UIEvent
    DeleteItineraryItemsEvent execute(DeleteItineraryItemsTransaction deleteItineraryItemsTransaction);
}
