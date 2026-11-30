package com.disney.wdpro.ticketsandpasses.ui.managers;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.p;
import com.google.common.collect.n1;
import com.squareup.otto.Bus;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class OfflineContentManagerImpl implements OfflineContentManager {
    private final Bus bus;
    private int currentPosition;
    private List<Entitlement> entitlements;
    private final EntitlementsManager entitlementsManager;
    private EntitlementsDataEvent lastCopyOfEntitlementsDataEvent;
    private long lastEvasRequestTimeOnResume;
    private String offlineCopyOwnerSWID;
    private final PersistenceManager persistenceManager;
    private final TicketsAndPassesProfileManager profileManager;
    private final v reachabilityMonitor;
    private final RemoteConfiguration remoteConfiguration;

    @Inject
    public OfflineContentManagerImpl(Bus bus, v vVar, EntitlementsManager entitlementsManager, TicketsAndPassesProfileManager ticketsAndPassesProfileManager, PersistenceManager persistenceManager, RemoteConfiguration remoteConfiguration) {
        this.reachabilityMonitor = vVar;
        this.entitlementsManager = entitlementsManager;
        this.persistenceManager = persistenceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.profileManager = ticketsAndPassesProfileManager;
        this.bus = bus;
    }

    private void checkAndUpdateOfflineCopyOwner(String str) {
        String str2 = this.offlineCopyOwnerSWID;
        if (str2 == null || !str2.equals(str)) {
            this.lastCopyOfEntitlementsDataEvent = null;
            this.offlineCopyOwnerSWID = str;
        }
    }

    private void postEvent(Handler handler, final Object obj) {
        handler.post(new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManagerImpl.1
            @Override // java.lang.Runnable
            public void run() {
                OfflineContentManagerImpl.this.bus.post(obj);
            }
        });
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public void clearRequests() {
        this.entitlementsManager.clearRequests();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public void fetchProfile() {
        postEvent(new Handler(Looper.getMainLooper()), this.profileManager.fetchProfile());
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public void fetchTicketsAndPasses(String str, p pVar, DisneyThemePark disneyThemePark) {
        checkAndUpdateOfflineCopyOwner(str);
        Handler handler = new Handler(Looper.getMainLooper());
        this.lastCopyOfEntitlementsDataEvent = this.persistenceManager.retrieveEntitlementsFromDisk(str);
        if (!hasOfflineCopyExpired()) {
            postEvent(handler, this.lastCopyOfEntitlementsDataEvent);
        }
        if (!isServiceReachable()) {
            EntitlementsDataEvent entitlementsDataEventBuild = new EntitlementsDataEvent.Builder().setError(new IOException("No connexion or service is not reachable!")).build();
            EntitlementsDataEvent entitlementsDataEvent = this.lastCopyOfEntitlementsDataEvent;
            if (entitlementsDataEvent != null) {
                entitlementsDataEventBuild = entitlementsDataEventBuild.createEventFromFailedResponse(entitlementsDataEvent);
            }
            postEvent(handler, entitlementsDataEventBuild);
            return;
        }
        EntitlementsDataEvent entitlementsDataEventFetchEntitlementsSynchronously = this.entitlementsManager.fetchEntitlementsSynchronously(str, pVar, disneyThemePark);
        if (entitlementsDataEventFetchEntitlementsSynchronously.isSuccess()) {
            EntitlementsDataEvent entitlementsDataEventCreateOfflineCopy = entitlementsDataEventFetchEntitlementsSynchronously.createOfflineCopy();
            this.lastCopyOfEntitlementsDataEvent = entitlementsDataEventCreateOfflineCopy;
            this.persistenceManager.writeEntitlementsToDisk(str, entitlementsDataEventCreateOfflineCopy);
            postEvent(handler, entitlementsDataEventFetchEntitlementsSynchronously);
            return;
        }
        EntitlementsDataEvent entitlementsDataEvent2 = this.lastCopyOfEntitlementsDataEvent;
        if (entitlementsDataEvent2 != null) {
            entitlementsDataEventFetchEntitlementsSynchronously = entitlementsDataEventFetchEntitlementsSynchronously.createEventFromFailedResponse(entitlementsDataEvent2);
        }
        postEvent(handler, entitlementsDataEventFetchEntitlementsSynchronously);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public void forceUpdatePreviousEvent() {
        this.reachabilityMonitor.q();
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public int getCurrentPosition() {
        return this.currentPosition;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public List<Entitlement> getEntitlements() {
        List<Entitlement> list = this.entitlements;
        return list == null ? n1.i() : list;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public long getLastEvasRequestTimeOnResume() {
        return this.lastEvasRequestTimeOnResume;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public boolean hasOfflineCopyExpired() {
        boolean z = true;
        if (this.lastCopyOfEntitlementsDataEvent != null) {
            int iIntValue = this.remoteConfiguration.getAsType("ticketsAndPassesCacheExpiry", Integer.class) != null ? ((Integer) this.remoteConfiguration.getAsType("ticketsAndPassesCacheExpiry", Integer.class)).intValue() : 0;
            if (iIntValue == -1) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.lastCopyOfEntitlementsDataEvent.getOfflineCopyTimeStamp().longValue();
            if (jCurrentTimeMillis <= ((long) iIntValue) * 1000 && jCurrentTimeMillis >= 0) {
                z = false;
            }
            if (z) {
                this.lastCopyOfEntitlementsDataEvent = null;
            }
        }
        return z;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public boolean isServiceReachable() {
        v.c cVarS = this.reachabilityMonitor.s();
        if (cVarS != null) {
            return cVarS.b();
        }
        return true;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public void setEntitlements(List<Entitlement> list) {
        this.entitlements = list;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager
    public void setLastEvasRequestTimeOnResume(long j) {
        this.lastEvasRequestTimeOnResume = j;
    }
}
