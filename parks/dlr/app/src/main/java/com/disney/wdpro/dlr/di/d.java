package com.disney.wdpro.dlr.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractorImpl;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d implements tk0.e<OfflineContentInteractor> {
    private final a module;
    private final tk0.j<OfflineContentInteractorImpl> offlineContentInteractorProvider;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;

    private d(a aVar, tk0.j<ProxyFactory> jVar, tk0.j<OfflineContentInteractorImpl> jVar2) {
        this.module = aVar;
        this.proxyFactoryProvider = jVar;
        this.offlineContentInteractorProvider = jVar2;
    }

    public static d a(a aVar, tk0.j<ProxyFactory> jVar, tk0.j<OfflineContentInteractorImpl> jVar2) {
        return new d(aVar, jVar, jVar2);
    }

    public static OfflineContentInteractor c(a aVar, ProxyFactory proxyFactory, OfflineContentInteractorImpl offlineContentInteractorImpl) {
        return (OfflineContentInteractor) tk0.i.e(aVar.c(proxyFactory, offlineContentInteractorImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OfflineContentInteractor get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OfflineContentInteractorImpl) this.offlineContentInteractorProvider.get());
    }
}
