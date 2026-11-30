package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceGlobalRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCommerceGlobalRepositoryFactory implements e<CommerceGlobalRepository> {
    private final j<w> databaseProvider;
    private final TicketCommerceUIModule module;

    private TicketCommerceUIModule_ProvideCommerceGlobalRepositoryFactory(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        this.module = ticketCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static TicketCommerceUIModule_ProvideCommerceGlobalRepositoryFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        return new TicketCommerceUIModule_ProvideCommerceGlobalRepositoryFactory(ticketCommerceUIModule, jVar);
    }

    public static CommerceGlobalRepository provideCommerceGlobalRepository(TicketCommerceUIModule ticketCommerceUIModule, w wVar) {
        return (CommerceGlobalRepository) i.e(ticketCommerceUIModule.provideCommerceGlobalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceGlobalRepository m5get() {
        return provideCommerceGlobalRepository(this.module, (w) this.databaseProvider.get());
    }
}
