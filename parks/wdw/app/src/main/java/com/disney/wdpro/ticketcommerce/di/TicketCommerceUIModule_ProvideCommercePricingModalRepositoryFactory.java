package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketcommerce.couchbase.CommercePricingModalRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCommercePricingModalRepositoryFactory implements e<CommercePricingModalRepository> {
    private final j<w> databaseProvider;
    private final TicketCommerceUIModule module;

    private TicketCommerceUIModule_ProvideCommercePricingModalRepositoryFactory(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        this.module = ticketCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static TicketCommerceUIModule_ProvideCommercePricingModalRepositoryFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar) {
        return new TicketCommerceUIModule_ProvideCommercePricingModalRepositoryFactory(ticketCommerceUIModule, jVar);
    }

    public static CommercePricingModalRepository provideCommercePricingModalRepository(TicketCommerceUIModule ticketCommerceUIModule, w wVar) {
        return (CommercePricingModalRepository) i.e(ticketCommerceUIModule.provideCommercePricingModalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommercePricingModalRepository m6get() {
        return provideCommercePricingModalRepository(this.module, (w) this.databaseProvider.get());
    }
}
