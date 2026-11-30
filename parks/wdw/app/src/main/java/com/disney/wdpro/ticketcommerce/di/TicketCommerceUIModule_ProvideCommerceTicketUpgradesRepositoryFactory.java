package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketUpgradesRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCommerceTicketUpgradesRepositoryFactory implements e<CommerceTicketUpgradesRepository> {
    private final j<w> databaseProvider;
    private final TicketCommerceUIModule module;

    private TicketCommerceUIModule_ProvideCommerceTicketUpgradesRepositoryFactory(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        this.module = ticketCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static TicketCommerceUIModule_ProvideCommerceTicketUpgradesRepositoryFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        return new TicketCommerceUIModule_ProvideCommerceTicketUpgradesRepositoryFactory(ticketCommerceUIModule, jVar);
    }

    public static CommerceTicketUpgradesRepository provideCommerceTicketUpgradesRepository(TicketCommerceUIModule ticketCommerceUIModule, w wVar) {
        return (CommerceTicketUpgradesRepository) i.e(ticketCommerceUIModule.provideCommerceTicketUpgradesRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceTicketUpgradesRepository m9get() {
        return provideCommerceTicketUpgradesRepository(this.module, (w) this.databaseProvider.get());
    }
}
