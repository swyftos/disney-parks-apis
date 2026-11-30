package com.disney.wdpro.itinerary_cache.domain.interactor;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.PreferencesUtils;
import com.disney.wdpro.itinerary_cache.domain.model.CleanCacheEvent;
import com.disney.wdpro.itinerary_cache.security.EncryptionHelper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class CleanCacheInteractorImpl implements CleanCacheInteractor {
    private final AuthenticationManager authenticationManager;
    private final Context context;
    private final ItineraryDatabase database;
    private final EncryptionHelper encryptionHelper = EncryptionHelper.getInstance();
    private final GuestDao guestDao;
    private final ItineraryCacheDao itineraryCacheDao;

    @Inject
    public CleanCacheInteractorImpl(AuthenticationManager authenticationManager, ItineraryDatabase itineraryDatabase, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, Context context) {
        this.authenticationManager = authenticationManager;
        this.database = itineraryDatabase;
        this.itineraryCacheDao = itineraryCacheDao;
        this.guestDao = guestDao;
        this.context = context;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.CleanCacheInteractor
    public CleanCacheEvent execute() {
        CleanCacheEvent cleanCacheEvent = new CleanCacheEvent();
        try {
            PreferencesUtils.resetTTLs(this.context);
            this.database.beginTransaction();
            SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid());
            this.itineraryCacheDao.cleanItineraryItems(securityStringWrapper);
            this.guestDao.cleanGuests(securityStringWrapper);
            this.database.setTransactionSuccessful();
            this.database.endTransaction();
            cleanCacheEvent.setResult(true);
            return cleanCacheEvent;
        } catch (Throwable th) {
            this.database.endTransaction();
            throw th;
        }
    }
}
