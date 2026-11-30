package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.PersistenceManagerImpl;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvidePersistenceManagerFactory implements tk0.e<PersistenceManager> {
    private final TicketsAndPassesModule module;
    private final j<PersistenceManagerImpl> persistenceManagerProvider;

    private TicketsAndPassesModule_ProvidePersistenceManagerFactory(TicketsAndPassesModule ticketsAndPassesModule, j<PersistenceManagerImpl> jVar) {
        this.module = ticketsAndPassesModule;
        this.persistenceManagerProvider = jVar;
    }

    public static TicketsAndPassesModule_ProvidePersistenceManagerFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<PersistenceManagerImpl> jVar) {
        return new TicketsAndPassesModule_ProvidePersistenceManagerFactory(ticketsAndPassesModule, jVar);
    }

    public static PersistenceManager providePersistenceManager(TicketsAndPassesModule ticketsAndPassesModule, PersistenceManagerImpl persistenceManagerImpl) {
        return (PersistenceManager) tk0.i.e(ticketsAndPassesModule.providePersistenceManager(persistenceManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PersistenceManager m28get() {
        return providePersistenceManager(this.module, (PersistenceManagerImpl) this.persistenceManagerProvider.get());
    }
}
