package com.disney.wdpro.locationservices.location_regions.security.di;

import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class LocationSecurityModule_ProvideKeyStoreManagerFactory implements e<KeyStoreManager> {
    private final j<KeyStoreManagerImpl> keyStoreManagerImplProvider;
    private final LocationSecurityModule module;

    private LocationSecurityModule_ProvideKeyStoreManagerFactory(LocationSecurityModule locationSecurityModule, j<KeyStoreManagerImpl> jVar) {
        this.module = locationSecurityModule;
        this.keyStoreManagerImplProvider = jVar;
    }

    public static LocationSecurityModule_ProvideKeyStoreManagerFactory create(LocationSecurityModule locationSecurityModule, j<KeyStoreManagerImpl> jVar) {
        return new LocationSecurityModule_ProvideKeyStoreManagerFactory(locationSecurityModule, jVar);
    }

    public static KeyStoreManager provideKeyStoreManager(LocationSecurityModule locationSecurityModule, KeyStoreManagerImpl keyStoreManagerImpl) {
        return (KeyStoreManager) i.e(locationSecurityModule.provideKeyStoreManager(keyStoreManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KeyStoreManager m186get() {
        return provideKeyStoreManager(this.module, (KeyStoreManagerImpl) this.keyStoreManagerImplProvider.get());
    }
}
