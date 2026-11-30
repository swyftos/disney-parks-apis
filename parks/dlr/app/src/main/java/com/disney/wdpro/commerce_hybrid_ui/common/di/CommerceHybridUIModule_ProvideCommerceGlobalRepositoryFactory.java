package com.disney.wdpro.commerce_hybrid_ui.common.di;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class CommerceHybridUIModule_ProvideCommerceGlobalRepositoryFactory implements e<CommerceGlobalRepository> {
    private final j<w> databaseProvider;
    private final CommerceHybridUIModule module;

    private CommerceHybridUIModule_ProvideCommerceGlobalRepositoryFactory(CommerceHybridUIModule commerceHybridUIModule, j<w> jVar) {
        this.module = commerceHybridUIModule;
        this.databaseProvider = jVar;
    }

    public static CommerceHybridUIModule_ProvideCommerceGlobalRepositoryFactory create(CommerceHybridUIModule commerceHybridUIModule, j<w> jVar) {
        return new CommerceHybridUIModule_ProvideCommerceGlobalRepositoryFactory(commerceHybridUIModule, jVar);
    }

    public static CommerceGlobalRepository provideCommerceGlobalRepository(CommerceHybridUIModule commerceHybridUIModule, w wVar) {
        return (CommerceGlobalRepository) i.e(commerceHybridUIModule.provideCommerceGlobalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceGlobalRepository m34get() {
        return provideCommerceGlobalRepository(this.module, (w) this.databaseProvider.get());
    }
}
