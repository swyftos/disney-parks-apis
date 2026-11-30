package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.couchbase.CommerceSpecialEventsRepository;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideSpecialEventsManagerFactory implements e<CBCommerceSpecialEventsManager> {
    private final j<CommerceSpecialEventsRepository> commerceSpecialEventsRepositoryProvider;
    private final SpecialEventCommerceUIModule module;

    private SpecialEventCommerceUIModule_ProvideSpecialEventsManagerFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<CommerceSpecialEventsRepository> jVar) {
        this.module = specialEventCommerceUIModule;
        this.commerceSpecialEventsRepositoryProvider = jVar;
    }

    public static SpecialEventCommerceUIModule_ProvideSpecialEventsManagerFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<CommerceSpecialEventsRepository> jVar) {
        return new SpecialEventCommerceUIModule_ProvideSpecialEventsManagerFactory(specialEventCommerceUIModule, jVar);
    }

    public static CBCommerceSpecialEventsManager provideSpecialEventsManager(SpecialEventCommerceUIModule specialEventCommerceUIModule, CommerceSpecialEventsRepository commerceSpecialEventsRepository) {
        return (CBCommerceSpecialEventsManager) i.e(specialEventCommerceUIModule.provideSpecialEventsManager(commerceSpecialEventsRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBCommerceSpecialEventsManager m16get() {
        return provideSpecialEventsManager(this.module, (CommerceSpecialEventsRepository) this.commerceSpecialEventsRepositoryProvider.get());
    }
}
