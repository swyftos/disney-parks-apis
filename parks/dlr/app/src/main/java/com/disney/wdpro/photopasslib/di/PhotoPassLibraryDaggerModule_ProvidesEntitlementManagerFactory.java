package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesEntitlementManagerFactory implements e<EntitlementManager> {
    private final j<EntitlementManagerImpl> entitlementManagerProvider;
    private final PhotoPassLibraryDaggerModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private PhotoPassLibraryDaggerModule_ProvidesEntitlementManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<EntitlementManagerImpl> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.proxyFactoryProvider = jVar;
        this.entitlementManagerProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesEntitlementManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ProxyFactory> jVar, j<EntitlementManagerImpl> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesEntitlementManagerFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static EntitlementManager providesEntitlementManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ProxyFactory proxyFactory, EntitlementManagerImpl entitlementManagerImpl) {
        return (EntitlementManager) i.e(photoPassLibraryDaggerModule.providesEntitlementManager(proxyFactory, entitlementManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementManager m191get() {
        return providesEntitlementManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (EntitlementManagerImpl) this.entitlementManagerProvider.get());
    }
}
