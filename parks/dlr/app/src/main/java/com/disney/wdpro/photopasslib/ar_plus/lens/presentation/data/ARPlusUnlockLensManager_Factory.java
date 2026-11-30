package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusUnlockLensManager_Factory implements e<ARPlusUnlockLensManager> {
    private final j<Gson> gsonProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private ARPlusUnlockLensManager_Factory(j<SharedPreferences> jVar, j<Gson> jVar2) {
        this.sharedPreferencesProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static ARPlusUnlockLensManager_Factory create(j<SharedPreferences> jVar, j<Gson> jVar2) {
        return new ARPlusUnlockLensManager_Factory(jVar, jVar2);
    }

    public static ARPlusUnlockLensManager newInstance(SharedPreferences sharedPreferences, Gson gson) {
        return new ARPlusUnlockLensManager(sharedPreferences, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusUnlockLensManager m10get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (Gson) this.gsonProvider.get());
    }
}
