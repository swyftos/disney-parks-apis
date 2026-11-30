package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorData;
import com.google.gson.Gson;
import dl0.e;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteConfigSharedPrefs_Factory implements e<RemoteConfigSharedPrefs> {
    private final j<WeakReference<Context>> appContextProvider;
    private final j<DefaultRemoteConfigGeneratorData> defaultConfigGeneratorProvider;
    private final j<Gson> gsonProvider;

    private RemoteConfigSharedPrefs_Factory(j<WeakReference<Context>> jVar, j<Gson> jVar2, j<DefaultRemoteConfigGeneratorData> jVar3) {
        this.appContextProvider = jVar;
        this.gsonProvider = jVar2;
        this.defaultConfigGeneratorProvider = jVar3;
    }

    public static RemoteConfigSharedPrefs_Factory create(j<WeakReference<Context>> jVar, j<Gson> jVar2, j<DefaultRemoteConfigGeneratorData> jVar3) {
        return new RemoteConfigSharedPrefs_Factory(jVar, jVar2, jVar3);
    }

    public static RemoteConfigSharedPrefs newInstance(WeakReference<Context> weakReference, Gson gson, DefaultRemoteConfigGeneratorData defaultRemoteConfigGeneratorData) {
        return new RemoteConfigSharedPrefs(weakReference, gson, defaultRemoteConfigGeneratorData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigSharedPrefs m377get() {
        return newInstance((WeakReference) this.appContextProvider.get(), (Gson) this.gsonProvider.get(), (DefaultRemoteConfigGeneratorData) this.defaultConfigGeneratorProvider.get());
    }
}
