package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideResortStaticContentRepositoryFactory implements e<ResortStaticContentRepository> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<ResortStaticContentRepositoryImpl> resortStaticContentRepositoryImplProvider;

    private ResortDetailModule_ProvideResortStaticContentRepositoryFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortStaticContentRepositoryImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.resortStaticContentRepositoryImplProvider = jVar2;
    }

    public static ResortDetailModule_ProvideResortStaticContentRepositoryFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<ResortStaticContentRepositoryImpl> jVar2) {
        return new ResortDetailModule_ProvideResortStaticContentRepositoryFactory(resortDetailModule, jVar, jVar2);
    }

    public static ResortStaticContentRepository provideResortStaticContentRepository(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, ResortStaticContentRepositoryImpl resortStaticContentRepositoryImpl) {
        return (ResortStaticContentRepository) i.e(resortDetailModule.provideResortStaticContentRepository(proxyFactory, resortStaticContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortStaticContentRepository m305get() {
        return provideResortStaticContentRepository(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortStaticContentRepositoryImpl) this.resortStaticContentRepositoryImplProvider.get());
    }
}
