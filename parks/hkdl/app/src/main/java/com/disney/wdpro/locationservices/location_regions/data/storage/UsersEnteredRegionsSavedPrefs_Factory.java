package com.disney.wdpro.locationservices.location_regions.data.storage;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.google.gson.Gson;
import dl0.e;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class UsersEnteredRegionsSavedPrefs_Factory implements e<UsersEnteredRegionsSavedPrefs> {
    private final j<WeakReference<Context>> appContextProvider;
    private final j<AESCryptoWorker> cryptoWorkerProvider;
    private final j<Gson> gsonProvider;
    private final j<KeyStoreManager> keyStoreManagerProvider;

    private UsersEnteredRegionsSavedPrefs_Factory(j<WeakReference<Context>> jVar, j<KeyStoreManager> jVar2, j<AESCryptoWorker> jVar3, j<Gson> jVar4) {
        this.appContextProvider = jVar;
        this.keyStoreManagerProvider = jVar2;
        this.cryptoWorkerProvider = jVar3;
        this.gsonProvider = jVar4;
    }

    public static UsersEnteredRegionsSavedPrefs_Factory create(j<WeakReference<Context>> jVar, j<KeyStoreManager> jVar2, j<AESCryptoWorker> jVar3, j<Gson> jVar4) {
        return new UsersEnteredRegionsSavedPrefs_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static UsersEnteredRegionsSavedPrefs newInstance(WeakReference<Context> weakReference, KeyStoreManager keyStoreManager, AESCryptoWorker aESCryptoWorker, Gson gson) {
        return new UsersEnteredRegionsSavedPrefs(weakReference, keyStoreManager, aESCryptoWorker, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UsersEnteredRegionsSavedPrefs m365get() {
        return newInstance((WeakReference) this.appContextProvider.get(), (KeyStoreManager) this.keyStoreManagerProvider.get(), (AESCryptoWorker) this.cryptoWorkerProvider.get(), (Gson) this.gsonProvider.get());
    }
}
