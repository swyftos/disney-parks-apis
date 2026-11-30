package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceGlobalRepository;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideCommerceGlobalRepositoryFactory implements tk0.e<CommerceGlobalRepository> {
    private final j<w> databaseProvider;
    private final TicketsAndPassesModule module;

    private TicketsAndPassesModule_ProvideCommerceGlobalRepositoryFactory(TicketsAndPassesModule ticketsAndPassesModule, j<w> jVar) {
        this.module = ticketsAndPassesModule;
        this.databaseProvider = jVar;
    }

    public static TicketsAndPassesModule_ProvideCommerceGlobalRepositoryFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<w> jVar) {
        return new TicketsAndPassesModule_ProvideCommerceGlobalRepositoryFactory(ticketsAndPassesModule, jVar);
    }

    public static CommerceGlobalRepository provideCommerceGlobalRepository(TicketsAndPassesModule ticketsAndPassesModule, w wVar) {
        return (CommerceGlobalRepository) tk0.i.e(ticketsAndPassesModule.provideCommerceGlobalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceGlobalRepository m22get() {
        return provideCommerceGlobalRepository(this.module, (w) this.databaseProvider.get());
    }
}
