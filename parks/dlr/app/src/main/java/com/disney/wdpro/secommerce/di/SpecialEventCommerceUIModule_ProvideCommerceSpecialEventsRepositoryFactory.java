package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.secommerce.couchbase.CommerceSpecialEventsRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideCommerceSpecialEventsRepositoryFactory implements e<CommerceSpecialEventsRepository> {
    private final j<w> databaseProvider;
    private final SpecialEventCommerceUIModule module;

    private SpecialEventCommerceUIModule_ProvideCommerceSpecialEventsRepositoryFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<w> jVar) {
        this.module = specialEventCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static SpecialEventCommerceUIModule_ProvideCommerceSpecialEventsRepositoryFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<w> jVar) {
        return new SpecialEventCommerceUIModule_ProvideCommerceSpecialEventsRepositoryFactory(specialEventCommerceUIModule, jVar);
    }

    public static CommerceSpecialEventsRepository provideCommerceSpecialEventsRepository(SpecialEventCommerceUIModule specialEventCommerceUIModule, w wVar) {
        return (CommerceSpecialEventsRepository) i.e(specialEventCommerceUIModule.provideCommerceSpecialEventsRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceSpecialEventsRepository m5get() {
        return provideCommerceSpecialEventsRepository(this.module, (w) this.databaseProvider.get());
    }
}
