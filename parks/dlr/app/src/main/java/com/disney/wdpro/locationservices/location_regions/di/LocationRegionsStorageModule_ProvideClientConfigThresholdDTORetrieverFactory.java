package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.retriever.ClientConfigThresholdDTORetriever;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsStorageModule_ProvideClientConfigThresholdDTORetrieverFactory implements e<ClientConfigThresholdDTORetriever> {
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideClientConfigThresholdDTORetrieverFactory(LocationRegionsStorageModule locationRegionsStorageModule) {
        this.module = locationRegionsStorageModule;
    }

    public static LocationRegionsStorageModule_ProvideClientConfigThresholdDTORetrieverFactory create(LocationRegionsStorageModule locationRegionsStorageModule) {
        return new LocationRegionsStorageModule_ProvideClientConfigThresholdDTORetrieverFactory(locationRegionsStorageModule);
    }

    public static ClientConfigThresholdDTORetriever provideClientConfigThresholdDTORetriever(LocationRegionsStorageModule locationRegionsStorageModule) {
        return (ClientConfigThresholdDTORetriever) i.e(locationRegionsStorageModule.provideClientConfigThresholdDTORetriever());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ClientConfigThresholdDTORetriever m160get() {
        return provideClientConfigThresholdDTORetriever(this.module);
    }
}
