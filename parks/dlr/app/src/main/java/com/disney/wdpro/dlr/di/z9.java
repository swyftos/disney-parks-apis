package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class z9 implements tk0.e<ResortManager> {
    private final t9 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<ResortManagerImpl> resortManagerImplProvider;

    private z9(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<ResortManagerImpl> jVar2) {
        this.module = t9Var;
        this.proxyFactoryProvider = jVar;
        this.resortManagerImplProvider = jVar2;
    }

    public static z9 a(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<ResortManagerImpl> jVar2) {
        return new z9(t9Var, jVar, jVar2);
    }

    public static ResortManager c(t9 t9Var, ProxyFactory proxyFactory, ResortManagerImpl resortManagerImpl) {
        return (ResortManager) tk0.i.e(t9Var.f(proxyFactory, resortManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ResortManagerImpl) this.resortManagerImplProvider.get());
    }
}
