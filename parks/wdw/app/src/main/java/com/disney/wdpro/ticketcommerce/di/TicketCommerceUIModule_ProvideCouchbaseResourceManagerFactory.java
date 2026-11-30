package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.ticketcommerce.couchbase.CommercePricingModalRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketModsRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketSalesRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketUpgradesRepository;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCouchbaseResourceManagerFactory implements e<CouchbaseResourceManager> {
    private final TicketCommerceUIModule module;
    private final j<CommercePricingModalRepository> pricingModalRepositoryProvider;
    private final j<CommerceTicketModsRepository> ticketModsRepositoryProvider;
    private final j<CommerceTicketSalesRepository> ticketSalesRepositoryProvider;
    private final j<CommerceTicketUpgradesRepository> ticketUpgradesRepositoryProvider;

    private TicketCommerceUIModule_ProvideCouchbaseResourceManagerFactory(TicketCommerceUIModule ticketCommerceUIModule, j<CommerceTicketSalesRepository> jVar, j<CommerceTicketModsRepository> jVar2, j<CommerceTicketUpgradesRepository> jVar3, j<CommercePricingModalRepository> jVar4) {
        this.module = ticketCommerceUIModule;
        this.ticketSalesRepositoryProvider = jVar;
        this.ticketModsRepositoryProvider = jVar2;
        this.ticketUpgradesRepositoryProvider = jVar3;
        this.pricingModalRepositoryProvider = jVar4;
    }

    public static TicketCommerceUIModule_ProvideCouchbaseResourceManagerFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<CommerceTicketSalesRepository> jVar, j<CommerceTicketModsRepository> jVar2, j<CommerceTicketUpgradesRepository> jVar3, j<CommercePricingModalRepository> jVar4) {
        return new TicketCommerceUIModule_ProvideCouchbaseResourceManagerFactory(ticketCommerceUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static CouchbaseResourceManager provideCouchbaseResourceManager(TicketCommerceUIModule ticketCommerceUIModule, CommerceTicketSalesRepository commerceTicketSalesRepository, CommerceTicketModsRepository commerceTicketModsRepository, CommerceTicketUpgradesRepository commerceTicketUpgradesRepository, CommercePricingModalRepository commercePricingModalRepository) {
        return (CouchbaseResourceManager) i.e(ticketCommerceUIModule.provideCouchbaseResourceManager(commerceTicketSalesRepository, commerceTicketModsRepository, commerceTicketUpgradesRepository, commercePricingModalRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CouchbaseResourceManager m11get() {
        return provideCouchbaseResourceManager(this.module, (CommerceTicketSalesRepository) this.ticketSalesRepositoryProvider.get(), (CommerceTicketModsRepository) this.ticketModsRepositoryProvider.get(), (CommerceTicketUpgradesRepository) this.ticketUpgradesRepositoryProvider.get(), (CommercePricingModalRepository) this.pricingModalRepositoryProvider.get());
    }
}
