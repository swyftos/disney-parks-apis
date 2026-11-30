package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access.RemoteConfigQuery;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.google.gson.Gson;
import dl0.e;
import dl0.i;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideRemoteConfigDataAccessFactory implements e<DataAccess<ClientConfigData, RemoteConfigQuery>> {
    private final j<WeakReference<Context>> contextProvider;
    private final j<DefaultRemoteConfigGeneratorData> defaultRemoteConfigGeneratorProvider;
    private final j<Gson> gsonProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideRemoteConfigDataAccessFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<WeakReference<Context>> jVar, j<Gson> jVar2, j<DefaultRemoteConfigGeneratorData> jVar3) {
        this.module = locationRegionsStorageModule;
        this.contextProvider = jVar;
        this.gsonProvider = jVar2;
        this.defaultRemoteConfigGeneratorProvider = jVar3;
    }

    public static LocationRegionsStorageModule_ProvideRemoteConfigDataAccessFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<WeakReference<Context>> jVar, j<Gson> jVar2, j<DefaultRemoteConfigGeneratorData> jVar3) {
        return new LocationRegionsStorageModule_ProvideRemoteConfigDataAccessFactory(locationRegionsStorageModule, jVar, jVar2, jVar3);
    }

    public static DataAccess<ClientConfigData, RemoteConfigQuery> provideRemoteConfigDataAccess(LocationRegionsStorageModule locationRegionsStorageModule, WeakReference<Context> weakReference, Gson gson, DefaultRemoteConfigGeneratorData defaultRemoteConfigGeneratorData) {
        return (DataAccess) i.e(locationRegionsStorageModule.provideRemoteConfigDataAccess(weakReference, gson, defaultRemoteConfigGeneratorData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DataAccess<ClientConfigData, RemoteConfigQuery> m434get() {
        return provideRemoteConfigDataAccess(this.module, (WeakReference) this.contextProvider.get(), (Gson) this.gsonProvider.get(), (DefaultRemoteConfigGeneratorData) this.defaultRemoteConfigGeneratorProvider.get());
    }
}
