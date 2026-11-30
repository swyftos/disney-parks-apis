package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl.SelfEncodingRepositoryImpl;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideSelfEncodingRepositoryFactory implements e<SelfEncodingRepository> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<SelfEncodingRepositoryImpl> selfEncodingRepositoryImplProvider;

    private ResortDetailModule_ProvideSelfEncodingRepositoryFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<SelfEncodingRepositoryImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.selfEncodingRepositoryImplProvider = jVar2;
    }

    public static ResortDetailModule_ProvideSelfEncodingRepositoryFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<SelfEncodingRepositoryImpl> jVar2) {
        return new ResortDetailModule_ProvideSelfEncodingRepositoryFactory(resortDetailModule, jVar, jVar2);
    }

    public static SelfEncodingRepository provideSelfEncodingRepository(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, SelfEncodingRepositoryImpl selfEncodingRepositoryImpl) {
        return (SelfEncodingRepository) i.e(resortDetailModule.provideSelfEncodingRepository(proxyFactory, selfEncodingRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodingRepository m314get() {
        return provideSelfEncodingRepository(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (SelfEncodingRepositoryImpl) this.selfEncodingRepositoryImplProvider.get());
    }
}
