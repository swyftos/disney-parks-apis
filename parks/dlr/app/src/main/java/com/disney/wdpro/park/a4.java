package com.disney.wdpro.park;

import com.disney.wdpro.commons.config.manager.RemoteConfigManager;
import com.disney.wdpro.commons.config.manager.RemoteConfigManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class a4 implements tk0.e<RemoteConfigManager> {
    private final n1 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RemoteConfigManagerImpl> vendomaticManagerProvider;

    private a4(n1 n1Var, tk0.j<ProxyFactory> jVar, tk0.j<RemoteConfigManagerImpl> jVar2) {
        this.module = n1Var;
        this.proxyFactoryProvider = jVar;
        this.vendomaticManagerProvider = jVar2;
    }

    public static a4 a(n1 n1Var, tk0.j<ProxyFactory> jVar, tk0.j<RemoteConfigManagerImpl> jVar2) {
        return new a4(n1Var, jVar, jVar2);
    }

    public static RemoteConfigManager c(n1 n1Var, ProxyFactory proxyFactory, RemoteConfigManagerImpl remoteConfigManagerImpl) {
        return (RemoteConfigManager) tk0.i.e(n1Var.L0(proxyFactory, remoteConfigManagerImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RemoteConfigManagerImpl) this.vendomaticManagerProvider.get());
    }
}
