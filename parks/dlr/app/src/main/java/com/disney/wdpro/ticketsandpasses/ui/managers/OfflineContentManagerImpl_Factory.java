package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.monitor.v;
import com.squareup.otto.Bus;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class OfflineContentManagerImpl_Factory implements tk0.e<OfflineContentManagerImpl> {
    private final j<Bus> busProvider;
    private final j<EntitlementsManager> entitlementsManagerProvider;
    private final j<PersistenceManager> persistenceManagerProvider;
    private final j<TicketsAndPassesProfileManager> profileManagerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private OfflineContentManagerImpl_Factory(j<Bus> jVar, j<v> jVar2, j<EntitlementsManager> jVar3, j<TicketsAndPassesProfileManager> jVar4, j<PersistenceManager> jVar5, j<RemoteConfiguration> jVar6) {
        this.busProvider = jVar;
        this.reachabilityMonitorProvider = jVar2;
        this.entitlementsManagerProvider = jVar3;
        this.profileManagerProvider = jVar4;
        this.persistenceManagerProvider = jVar5;
        this.remoteConfigurationProvider = jVar6;
    }

    public static OfflineContentManagerImpl_Factory create(j<Bus> jVar, j<v> jVar2, j<EntitlementsManager> jVar3, j<TicketsAndPassesProfileManager> jVar4, j<PersistenceManager> jVar5, j<RemoteConfiguration> jVar6) {
        return new OfflineContentManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OfflineContentManagerImpl newInstance(Bus bus, v vVar, EntitlementsManager entitlementsManager, TicketsAndPassesProfileManager ticketsAndPassesProfileManager, PersistenceManager persistenceManager, RemoteConfiguration remoteConfiguration) {
        return new OfflineContentManagerImpl(bus, vVar, entitlementsManager, ticketsAndPassesProfileManager, persistenceManager, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OfflineContentManagerImpl m55get() {
        return newInstance((Bus) this.busProvider.get(), (v) this.reachabilityMonitorProvider.get(), (EntitlementsManager) this.entitlementsManagerProvider.get(), (TicketsAndPassesProfileManager) this.profileManagerProvider.get(), (PersistenceManager) this.persistenceManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
