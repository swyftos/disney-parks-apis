package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.commons.manager.ResortStaticContentRepository;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class aa implements tk0.e<ResortStaticContentRepository> {
    private final t9 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<ResortStaticContentRepositoryImpl> resortStaticContentRepositoryImplProvider;

    private aa(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<ResortStaticContentRepositoryImpl> jVar2) {
        this.module = t9Var;
        this.proxyFactoryProvider = jVar;
        this.resortStaticContentRepositoryImplProvider = jVar2;
    }

    public static aa a(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<ResortStaticContentRepositoryImpl> jVar2) {
        return new aa(t9Var, jVar, jVar2);
    }

    public static ResortStaticContentRepository c(t9 t9Var, ProxyFactory proxyFactory, ResortStaticContentRepositoryImpl resortStaticContentRepositoryImpl) {
        return (ResortStaticContentRepository) tk0.i.e(t9Var.g(proxyFactory, resortStaticContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortStaticContentRepository get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortStaticContentRepositoryImpl) this.resortStaticContentRepositoryImplProvider.get());
    }
}
