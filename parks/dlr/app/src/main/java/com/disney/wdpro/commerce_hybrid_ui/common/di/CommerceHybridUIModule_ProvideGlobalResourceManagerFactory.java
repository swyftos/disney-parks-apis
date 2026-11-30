package com.disney.wdpro.commerce_hybrid_ui.common.di;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class CommerceHybridUIModule_ProvideGlobalResourceManagerFactory implements e<GlobalResourceManager> {
    private final CommerceHybridUIModule module;
    private final j<CommerceGlobalRepository> repositoryProvider;

    private CommerceHybridUIModule_ProvideGlobalResourceManagerFactory(CommerceHybridUIModule commerceHybridUIModule, j<CommerceGlobalRepository> jVar) {
        this.module = commerceHybridUIModule;
        this.repositoryProvider = jVar;
    }

    public static CommerceHybridUIModule_ProvideGlobalResourceManagerFactory create(CommerceHybridUIModule commerceHybridUIModule, j<CommerceGlobalRepository> jVar) {
        return new CommerceHybridUIModule_ProvideGlobalResourceManagerFactory(commerceHybridUIModule, jVar);
    }

    public static GlobalResourceManager provideGlobalResourceManager(CommerceHybridUIModule commerceHybridUIModule, CommerceGlobalRepository commerceGlobalRepository) {
        return (GlobalResourceManager) i.e(commerceHybridUIModule.provideGlobalResourceManager(commerceGlobalRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GlobalResourceManager m35get() {
        return provideGlobalResourceManager(this.module, (CommerceGlobalRepository) this.repositoryProvider.get());
    }
}
