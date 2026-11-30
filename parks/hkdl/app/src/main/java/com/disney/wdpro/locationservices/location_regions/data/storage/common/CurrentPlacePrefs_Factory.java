package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import com.google.gson.Gson;
import dl0.e;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CurrentPlacePrefs_Factory implements e<CurrentPlacePrefs> {
    private final j<WeakReference<Context>> appContextProvider;
    private final j<Gson> gsonProvider;

    private CurrentPlacePrefs_Factory(j<WeakReference<Context>> jVar, j<Gson> jVar2) {
        this.appContextProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static CurrentPlacePrefs_Factory create(j<WeakReference<Context>> jVar, j<Gson> jVar2) {
        return new CurrentPlacePrefs_Factory(jVar, jVar2);
    }

    public static CurrentPlacePrefs newInstance(WeakReference<Context> weakReference, Gson gson) {
        return new CurrentPlacePrefs(weakReference, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CurrentPlacePrefs m367get() {
        return newInstance((WeakReference) this.appContextProvider.get(), (Gson) this.gsonProvider.get());
    }
}
