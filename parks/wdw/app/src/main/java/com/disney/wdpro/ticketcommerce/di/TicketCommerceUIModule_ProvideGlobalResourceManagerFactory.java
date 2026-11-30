package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideGlobalResourceManagerFactory implements e<GlobalResourceManager> {
    private final j<a> appVersionUtilsProvider;
    private final TicketCommerceUIModule module;
    private final j<CommerceGlobalRepository> repositoryProvider;

    private TicketCommerceUIModule_ProvideGlobalResourceManagerFactory(TicketCommerceUIModule ticketCommerceUIModule, j<CommerceGlobalRepository> jVar, j<a> jVar2) {
        this.module = ticketCommerceUIModule;
        this.repositoryProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideGlobalResourceManagerFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<CommerceGlobalRepository> jVar, j<a> jVar2) {
        return new TicketCommerceUIModule_ProvideGlobalResourceManagerFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static GlobalResourceManager provideGlobalResourceManager(TicketCommerceUIModule ticketCommerceUIModule, CommerceGlobalRepository commerceGlobalRepository, a aVar) {
        return (GlobalResourceManager) i.e(ticketCommerceUIModule.provideGlobalResourceManager(commerceGlobalRepository, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalResourceManager m15get() {
        return provideGlobalResourceManager(this.module, (CommerceGlobalRepository) this.repositoryProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
