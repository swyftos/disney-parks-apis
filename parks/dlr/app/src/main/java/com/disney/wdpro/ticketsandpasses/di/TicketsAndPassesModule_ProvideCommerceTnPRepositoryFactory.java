package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketsandpasses.couchbase.CommerceTnPRepository;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideCommerceTnPRepositoryFactory implements tk0.e<CommerceTnPRepository> {
    private final j<w> databaseProvider;
    private final TicketsAndPassesModule module;

    private TicketsAndPassesModule_ProvideCommerceTnPRepositoryFactory(TicketsAndPassesModule ticketsAndPassesModule, j<w> jVar) {
        this.module = ticketsAndPassesModule;
        this.databaseProvider = jVar;
    }

    public static TicketsAndPassesModule_ProvideCommerceTnPRepositoryFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<w> jVar) {
        return new TicketsAndPassesModule_ProvideCommerceTnPRepositoryFactory(ticketsAndPassesModule, jVar);
    }

    public static CommerceTnPRepository provideCommerceTnPRepository(TicketsAndPassesModule ticketsAndPassesModule, w wVar) {
        return (CommerceTnPRepository) tk0.i.e(ticketsAndPassesModule.provideCommerceTnPRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceTnPRepository m23get() {
        return provideCommerceTnPRepository(this.module, (w) this.databaseProvider.get());
    }
}
