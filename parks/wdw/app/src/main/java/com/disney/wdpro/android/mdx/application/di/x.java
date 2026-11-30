package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractorImpl;

/* JADX INFO: loaded from: classes32.dex */
public final class x implements jm0.e<OfflineContentInteractor> {
    private final w module;
    private final jm0.j<OfflineContentInteractorImpl> offlineContentInteractorProvider;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private x(w wVar, jm0.j<ProxyFactory> jVar, jm0.j<OfflineContentInteractorImpl> jVar2) {
        this.module = wVar;
        this.proxyFactoryProvider = jVar;
        this.offlineContentInteractorProvider = jVar2;
    }

    public static x a(w wVar, jm0.j<ProxyFactory> jVar, jm0.j<OfflineContentInteractorImpl> jVar2) {
        return new x(wVar, jVar, jVar2);
    }

    public static OfflineContentInteractor c(w wVar, ProxyFactory proxyFactory, OfflineContentInteractorImpl offlineContentInteractorImpl) {
        return (OfflineContentInteractor) jm0.i.e(wVar.a(proxyFactory, offlineContentInteractorImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OfflineContentInteractor get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (OfflineContentInteractorImpl) this.offlineContentInteractorProvider.get());
    }
}
