package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GPSPointsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.google.gson.Gson;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideGPSPointsRoomMapperFactory implements e<GPSPointsRoomMapper> {
    private final j<AESCryptoWorker> aesCryptoWorkerProvider;
    private final j<Gson> gsonProvider;
    private final j<KeyStoreManager> keyStoreManagerProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideGPSPointsRoomMapperFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<Gson> jVar, j<KeyStoreManager> jVar2, j<AESCryptoWorker> jVar3) {
        this.module = locationRegionsStorageModule;
        this.gsonProvider = jVar;
        this.keyStoreManagerProvider = jVar2;
        this.aesCryptoWorkerProvider = jVar3;
    }

    public static LocationRegionsStorageModule_ProvideGPSPointsRoomMapperFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<Gson> jVar, j<KeyStoreManager> jVar2, j<AESCryptoWorker> jVar3) {
        return new LocationRegionsStorageModule_ProvideGPSPointsRoomMapperFactory(locationRegionsStorageModule, jVar, jVar2, jVar3);
    }

    public static GPSPointsRoomMapper provideGPSPointsRoomMapper(LocationRegionsStorageModule locationRegionsStorageModule, Gson gson, KeyStoreManager keyStoreManager, AESCryptoWorker aESCryptoWorker) {
        return (GPSPointsRoomMapper) i.e(locationRegionsStorageModule.provideGPSPointsRoomMapper(gson, keyStoreManager, aESCryptoWorker));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPSPointsRoomMapper m427get() {
        return provideGPSPointsRoomMapper(this.module, (Gson) this.gsonProvider.get(), (KeyStoreManager) this.keyStoreManagerProvider.get(), (AESCryptoWorker) this.aesCryptoWorkerProvider.get());
    }
}
