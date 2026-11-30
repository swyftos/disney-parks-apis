package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.google.gson.Gson;
import dl0.e;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsLastSavedLocationPrefs_Factory implements e<LocationRegionsLastSavedLocationPrefs> {
    private final j<WeakReference<Context>> appContextProvider;
    private final j<AESCryptoWorker> cryptoWorkerProvider;
    private final j<Gson> gsonProvider;
    private final j<KeyStoreManager> keyStoreManagerProvider;

    private LocationRegionsLastSavedLocationPrefs_Factory(j<WeakReference<Context>> jVar, j<KeyStoreManager> jVar2, j<AESCryptoWorker> jVar3, j<Gson> jVar4) {
        this.appContextProvider = jVar;
        this.keyStoreManagerProvider = jVar2;
        this.cryptoWorkerProvider = jVar3;
        this.gsonProvider = jVar4;
    }

    public static LocationRegionsLastSavedLocationPrefs_Factory create(j<WeakReference<Context>> jVar, j<KeyStoreManager> jVar2, j<AESCryptoWorker> jVar3, j<Gson> jVar4) {
        return new LocationRegionsLastSavedLocationPrefs_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LocationRegionsLastSavedLocationPrefs newInstance(WeakReference<Context> weakReference, KeyStoreManager keyStoreManager, AESCryptoWorker aESCryptoWorker, Gson gson) {
        return new LocationRegionsLastSavedLocationPrefs(weakReference, keyStoreManager, aESCryptoWorker, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsLastSavedLocationPrefs m370get() {
        return newInstance((WeakReference) this.appContextProvider.get(), (KeyStoreManager) this.keyStoreManagerProvider.get(), (AESCryptoWorker) this.cryptoWorkerProvider.get(), (Gson) this.gsonProvider.get());
    }
}
