package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideGlobalResourceManagerFactory implements e<GlobalResourceManager> {
    private final SpecialEventCommerceUIModule module;
    private final j<CommerceGlobalRepository> repositoryProvider;

    private SpecialEventCommerceUIModule_ProvideGlobalResourceManagerFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<CommerceGlobalRepository> jVar) {
        this.module = specialEventCommerceUIModule;
        this.repositoryProvider = jVar;
    }

    public static SpecialEventCommerceUIModule_ProvideGlobalResourceManagerFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<CommerceGlobalRepository> jVar) {
        return new SpecialEventCommerceUIModule_ProvideGlobalResourceManagerFactory(specialEventCommerceUIModule, jVar);
    }

    public static GlobalResourceManager provideGlobalResourceManager(SpecialEventCommerceUIModule specialEventCommerceUIModule, CommerceGlobalRepository commerceGlobalRepository) {
        return (GlobalResourceManager) i.e(specialEventCommerceUIModule.provideGlobalResourceManager(commerceGlobalRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalResourceManager m9get() {
        return provideGlobalResourceManager(this.module, (CommerceGlobalRepository) this.repositoryProvider.get());
    }
}
