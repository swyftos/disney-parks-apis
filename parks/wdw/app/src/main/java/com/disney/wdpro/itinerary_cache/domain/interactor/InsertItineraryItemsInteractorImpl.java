package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.InsertItineraryItemsTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.InsertItineraryItemsEvent;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class InsertItineraryItemsInteractorImpl implements InsertItineraryItemsInteractor {
    private final AuthenticationManager authenticationManager;
    private final ItineraryItemEntityInserter itineraryItemEntityInserter;

    @Inject
    public InsertItineraryItemsInteractorImpl(AuthenticationManager authenticationManager, ItineraryItemEntityInserter itineraryItemEntityInserter) {
        this.authenticationManager = authenticationManager;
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
