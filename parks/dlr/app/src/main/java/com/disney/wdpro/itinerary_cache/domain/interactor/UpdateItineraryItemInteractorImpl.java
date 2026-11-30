package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.UpdateItineraryItemTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.UpdateItineraryItemEvent;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.security.EncryptionHelper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import java.util.Date;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Singleton
public class UpdateItineraryItemInteractorImpl implements UpdateItineraryItemInteractor {
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private final ItineraryDatabase database;
    private final EncryptionHelper encryptionHelper = EncryptionHelper.getInstance();
    private final ItineraryCacheDao itineraryCacheDao;
    private final ItineraryItemEntityInserter itineraryItemEntityInserter;

    @Inject
    public UpdateItineraryItemInteractorImpl(com.disney.wdpro.httpclient.authentication.f fVar, ItineraryCacheDao itineraryCacheDao, ItineraryDatabase itineraryDatabase, ItineraryItemEntityInserter itineraryItemEntityInserter) {
        this.authenticationManager = fVar;
        this.database = itineraryDatabase;
        this.itineraryCacheDao = itineraryCacheDao;
        this.itineraryItemEntityInserter = itineraryItemEntityInserter;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.UpdateItineraryItemInteractor
    public UpdateItineraryItemEvent execute(UpdateItineraryItemTransaction updateItineraryItemTransaction) {
        UpdateItineraryItemEvent updateItineraryItemEvent = new UpdateItineraryItemEvent();
        SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, updateItineraryItemTransaction.getItemToDelete().getId());
        try {
            this.database.beginTransaction();
            this.itineraryCacheDao.updateEntityStatus(securityStringWrapper, EntityStatus.LOCALLY_DELETED, new Date());
            this.itineraryItemEntityInserter.insertItineraryItem(this.authenticationManager.getUserSwid(), updateItineraryItemTransaction.getItemToInsert(), EntityStatus.LOCALLY_MODIFIED);
            this.database.setTransactionSuccessful();
            this.database.endTransaction();
            updateItineraryItemEvent.setResult(true);
            return updateItineraryItemEvent;
        } catch (Throwable th) {
            this.database.endTransaction();
            throw th;
        }
    }
}
