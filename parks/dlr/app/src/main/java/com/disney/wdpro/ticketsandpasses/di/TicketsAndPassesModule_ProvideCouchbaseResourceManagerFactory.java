package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceTnPRepository;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideCouchbaseResourceManagerFactory implements tk0.e<CouchbaseResourceManager> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<CommerceGlobalRepository> globalRepositoryProvider;
    private final TicketsAndPassesModule module;
    private final j<CommerceTnPRepository> tnpRepositoryProvider;

    private TicketsAndPassesModule_ProvideCouchbaseResourceManagerFactory(TicketsAndPassesModule ticketsAndPassesModule, j<CommerceGlobalRepository> jVar, j<CommerceTnPRepository> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.module = ticketsAndPassesModule;
        this.globalRepositoryProvider = jVar;
        this.tnpRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static TicketsAndPassesModule_ProvideCouchbaseResourceManagerFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<CommerceGlobalRepository> jVar, j<CommerceTnPRepository> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new TicketsAndPassesModule_ProvideCouchbaseResourceManagerFactory(ticketsAndPassesModule, jVar, jVar2, jVar3);
    }

    public static CouchbaseResourceManager provideCouchbaseResourceManager(TicketsAndPassesModule ticketsAndPassesModule, CommerceGlobalRepository commerceGlobalRepository, CommerceTnPRepository commerceTnPRepository, com.disney.wdpro.commons.utils.a aVar) {
        return (CouchbaseResourceManager) tk0.i.e(ticketsAndPassesModule.provideCouchbaseResourceManager(commerceGlobalRepository, commerceTnPRepository, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CouchbaseResourceManager m24get() {
        return provideCouchbaseResourceManager(this.module, (CommerceGlobalRepository) this.globalRepositoryProvider.get(), (CommerceTnPRepository) this.tnpRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
