package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketSalesRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCommerceTicketSalesRepositoryFactory implements e<CommerceTicketSalesRepository> {
    private final j<w> databaseProvider;
    private final TicketCommerceUIModule module;

    private TicketCommerceUIModule_ProvideCommerceTicketSalesRepositoryFactory(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        this.module = ticketCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static TicketCommerceUIModule_ProvideCommerceTicketSalesRepositoryFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        return new TicketCommerceUIModule_ProvideCommerceTicketSalesRepositoryFactory(ticketCommerceUIModule, jVar);
    }

    public static CommerceTicketSalesRepository provideCommerceTicketSalesRepository(TicketCommerceUIModule ticketCommerceUIModule, w wVar) {
        return (CommerceTicketSalesRepository) i.e(ticketCommerceUIModule.provideCommerceTicketSalesRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceTicketSalesRepository m8get() {
        return provideCommerceTicketSalesRepository(this.module, (w) this.databaseProvider.get());
    }
}
