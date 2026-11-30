package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.InsertItineraryItemsTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.InsertItineraryItemsEvent;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class InsertItineraryItemsInteractorImpl implements InsertItineraryItemsInteractor {
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private final ItineraryItemEntityInserter itineraryItemEntityInserter;

    @Inject
    public InsertItineraryItemsInteractorImpl(com.disney.wdpro.httpclient.authentication.f fVar, ItineraryItemEntityInserter itineraryItemEntityInserter) {
        this.authenticationManager = fVar;
        this.itineraryItemEntityInserter = itineraryItemEntityInserter;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.InsertItineraryItemsInteractor
    public InsertItineraryItemsEvent execute(InsertItineraryItemsTransaction insertItineraryItemsTransaction) {
        InsertItineraryItemsEvent insertItineraryItemsEvent = new InsertItineraryItemsEvent();
        this.itineraryItemEntityInserter.insertItineraryItems(this.authenticationManager.getUserSwid(), insertItineraryItemsTransaction.getItineraryItems(), EntityStatus.SYNCED);
        insertItineraryItemsEvent.setResult(true);
        return insertItineraryItemsEvent;
    }
}
