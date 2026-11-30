package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class CountryCodePrefs_Factory implements e<CountryCodePrefs> {
    private final j<WeakReference<Context>> appContextProvider;
    private final j<Gson> gsonProvider;

    private CountryCodePrefs_Factory(j<WeakReference<Context>> jVar, j<Gson> jVar2) {
        this.appContextProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static CountryCodePrefs_Factory create(j<WeakReference<Context>> jVar, j<Gson> jVar2) {
        return new CountryCodePrefs_Factory(jVar, jVar2);
    }

    public static CountryCodePrefs newInstance(WeakReference<Context> weakReference, Gson gson) {
        return new CountryCodePrefs(weakReference, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CountryCodePrefs m104get() {
        return newInstance((WeakReference) this.appContextProvider.get(), (Gson) this.gsonProvider.get());
    }
}
