package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.secommerce.couchbase.CommerceGlobalRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class SpecialEventCommerceUIModule_ProvideCommerceGlobalRepositoryFactory implements e<CommerceGlobalRepository> {
    private final j<w> databaseProvider;
    private final SpecialEventCommerceUIModule module;

    private SpecialEventCommerceUIModule_ProvideCommerceGlobalRepositoryFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<w> jVar) {
        this.module = specialEventCommerceUIModule;
        this.databaseProvider = jVar;
    }

    public static SpecialEventCommerceUIModule_ProvideCommerceGlobalRepositoryFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<w> jVar) {
        return new SpecialEventCommerceUIModule_ProvideCommerceGlobalRepositoryFactory(specialEventCommerceUIModule, jVar);
    }

    public static CommerceGlobalRepository provideCommerceGlobalRepository(SpecialEventCommerceUIModule specialEventCommerceUIModule, w wVar) {
        return (CommerceGlobalRepository) i.e(specialEventCommerceUIModule.provideCommerceGlobalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceGlobalRepository m237get() {
        return provideCommerceGlobalRepository(this.module, (w) this.databaseProvider.get());
    }
}
