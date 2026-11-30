package com.disney.wdpro.secommerce.mvp.interactors;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsResponseEvent;
import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;
import com.squareup.otto.Bus;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class OfflineContentInteractorImpl implements OfflineContentInteractor {
    private final Bus bus;
    private SpecialEventsResponseEvent lastCopyOfSpecialEventsResponseEvent;
    private String offlineCopyOwnerAffiliation;
    private final PersistenceInteractor persistenceInteractor;
    private final v reachabilityMonitor;
    private final SpecialEventsInteractor specialEventsInteractor;

    @Inject
    public OfflineContentInteractorImpl(Bus bus, v vVar, PersistenceInteractor persistenceInteractor, SpecialEventsInteractor specialEventsInteractor) {
        this.reachabilityMonitor = vVar;
        this.persistenceInteractor = persistenceInteractor;
        this.specialEventsInteractor = specialEventsInteractor;
        this.bus = bus;
    }

    private void checkAndUpdateOfflineCopyOwner(String str) {
        String str2 = this.offlineCopyOwnerAffiliation;
        if (str2 == null || !str2.equals(str)) {
            this.lastCopyOfSpecialEventsResponseEvent = null;
            this.offlineCopyOwnerAffiliation = str;
        }
    }

    private boolean hasOfflineCopyExpired() {
        boolean z = true;
        if (this.lastCopyOfSpecialEventsResponseEvent != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.lastCopyOfSpecialEventsResponseEvent.getOfflineCopyTimeStamp().longValue();
            if (jCurrentTimeMillis <= 7200000 && jCurrentTimeMillis >= 0) {
                z = false;
            }
            if (z) {
                this.lastCopyOfSpecialEventsResponseEvent = null;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postEvent$0(Object obj) {
        this.bus.post(obj);
    }

    private void postEvent(Handler handler, final Object obj) {
        handler.post(new Runnable() { // from class: com.disney.wdpro.secommerce.mvp.interactors.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$postEvent$0(obj);
            }
        });
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor
    public void fetchAllowedAffiliationsList() {
        this.specialEventsInteractor.fetchAllowedAffiliationsList();
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor
    public void fetchSpecialEvents(String str, AffiliationIdsResponse affiliationIdsResponse) {
        String userDefaultAffiliation = this.specialEventsInteractor.getUserDefaultAffiliation();
        checkAndUpdateOfflineCopyOwner(userDefaultAffiliation);
        Handler handler = new Handler(Looper.getMainLooper());
        boolean zHasOfflineCopyExpired = hasOfflineCopyExpired();
        boolean z = !zHasOfflineCopyExpired;
        if (zHasOfflineCopyExpired) {
            SpecialEventsResponseEvent specialEventsResponseEventRetrieveSpecialEventsFromDisk = this.persistenceInteractor.retrieveSpecialEventsFromDisk(userDefaultAffiliation);
            this.lastCopyOfSpecialEventsResponseEvent = specialEventsResponseEventRetrieveSpecialEventsFromDisk;
            z = specialEventsResponseEventRetrieveSpecialEventsFromDisk != null;
        }
        if (!isServiceReachable()) {
            if (z) {
                postEvent(handler, this.lastCopyOfSpecialEventsResponseEvent);
                return;
            }
            SpecialEventsResponseEvent specialEventsResponseEvent = new SpecialEventsResponseEvent();
            specialEventsResponseEvent.setError(new IOException("No connection or service is not reachable!"));
            postEvent(handler, specialEventsResponseEvent);
            return;
        }
        if (z) {
            postEvent(handler, this.lastCopyOfSpecialEventsResponseEvent);
        }
        SpecialEventsResponseEvent specialEventsResponseEventFetchData = this.specialEventsInteractor.fetchData(str, affiliationIdsResponse);
        if (specialEventsResponseEventFetchData == null || !specialEventsResponseEventFetchData.isSuccess()) {
            postEvent(handler, specialEventsResponseEventFetchData);
            return;
        }
        SpecialEventsResponseEvent specialEventsResponseEventCreateOfflineCopy = specialEventsResponseEventFetchData.createOfflineCopy();
        this.lastCopyOfSpecialEventsResponseEvent = specialEventsResponseEventCreateOfflineCopy;
        this.persistenceInteractor.writeSpecialEventsToDisk(userDefaultAffiliation, specialEventsResponseEventCreateOfflineCopy);
        postEvent(handler, specialEventsResponseEventFetchData);
    }

    @Override // com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor
    public boolean isServiceReachable() {
        v.c cVarS = this.reachabilityMonitor.s();
        if (cVarS != null) {
            return cVarS.b();
        }
        return true;
    }
}
