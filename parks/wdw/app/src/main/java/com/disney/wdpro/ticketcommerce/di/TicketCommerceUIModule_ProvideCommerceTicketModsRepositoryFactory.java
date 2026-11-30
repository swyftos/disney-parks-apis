package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketModsRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCommerceTicketModsRepositoryFactory implements e<CommerceTicketModsRepository> {
    private final j<w> databaseProvider;
    private final TicketCommerceUIModule module;

    private TicketCommerceUIModule_ProvideCommerceTicketModsRepositoryFactory(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        this.module = ticketCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static TicketCommerceUIModule_ProvideCommerceTicketModsRepositoryFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        return new TicketCommerceUIModule_ProvideCommerceTicketModsRepositoryFactory(ticketCommerceUIModule, jVar);
    }

    public static CommerceTicketModsRepository provideCommerceTicketModsRepository(TicketCommerceUIModule ticketCommerceUIModule, w wVar) {
        return (CommerceTicketModsRepository) i.e(ticketCommerceUIModule.provideCommerceTicketModsRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceTicketModsRepository m7get() {
        return provideCommerceTicketModsRepository(this.module, (w) this.databaseProvider.get());
    }
}
