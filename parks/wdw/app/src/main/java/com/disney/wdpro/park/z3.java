package com.disney.wdpro.park;

import com.disney.wdpro.commons.config.manager.RemoteConfigManager;
import com.disney.wdpro.commons.config.manager.RemoteConfigManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes22.dex */
public final class z3 implements jm0.e<RemoteConfigManager> {
    private final n1 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;
    private final jm0.j<RemoteConfigManagerImpl> vendomaticManagerProvider;

    private z3(n1 n1Var, jm0.j<ProxyFactory> jVar, jm0.j<RemoteConfigManagerImpl> jVar2) {
        this.module = n1Var;
        this.proxyFactoryProvider = jVar;
        this.vendomaticManagerProvider = jVar2;
    }

    public static z3 a(n1 n1Var, jm0.j<ProxyFactory> jVar, jm0.j<RemoteConfigManagerImpl> jVar2) {
        return new z3(n1Var, jVar, jVar2);
    }

    public static RemoteConfigManager c(n1 n1Var, ProxyFactory proxyFactory, RemoteConfigManagerImpl remoteConfigManagerImpl) {
        return (RemoteConfigManager) jm0.i.e(n1Var.K0(proxyFactory, remoteConfigManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RemoteConfigManagerImpl) this.vendomaticManagerProvider.get());
    }
}
