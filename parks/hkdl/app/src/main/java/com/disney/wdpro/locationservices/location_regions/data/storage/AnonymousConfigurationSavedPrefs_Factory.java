package com.disney.wdpro.locationservices.location_regions.data.storage;

import android.content.Context;
import com.google.gson.Gson;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class AnonymousConfigurationSavedPrefs_Factory implements e<AnonymousConfigurationSavedPrefs> {
    private final j<Context> contextProvider;
    private final j<Gson> gsonProvider;

    private AnonymousConfigurationSavedPrefs_Factory(j<Context> jVar, j<Gson> jVar2) {
        this.contextProvider = jVar;
        this.gsonProvider = jVar2;
    }

    public static AnonymousConfigurationSavedPrefs_Factory create(j<Context> jVar, j<Gson> jVar2) {
        return new AnonymousConfigurationSavedPrefs_Factory(jVar, jVar2);
    }

    public static AnonymousConfigurationSavedPrefs newInstance(Context context, Gson gson) {
        return new AnonymousConfigurationSavedPrefs(context, gson);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnonymousConfigurationSavedPrefs m364get() {
        return newInstance((Context) this.contextProvider.get(), (Gson) this.gsonProvider.get());
    }
}
