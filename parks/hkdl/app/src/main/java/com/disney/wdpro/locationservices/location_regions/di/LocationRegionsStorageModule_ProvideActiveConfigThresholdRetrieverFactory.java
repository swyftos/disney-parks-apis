package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.ActiveConfigThresholdManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.retriever.ClientConfigThresholdDTORetriever;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideActiveConfigThresholdRetrieverFactory implements e<ActiveConfigThresholdManager> {
    private final j<ClientConfigThresholdDTORetriever> clientConfigThresholdDTORetrieverProvider;
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideActiveConfigThresholdRetrieverFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<ClientConfigThresholdDTORetriever> jVar, j<DisneyLocationEventLogger> jVar2) {
        this.module = locationRegionsStorageModule;
        this.clientConfigThresholdDTORetrieverProvider = jVar;
        this.disneyLocationEventLoggerProvider = jVar2;
    }

    public static LocationRegionsStorageModule_ProvideActiveConfigThresholdRetrieverFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<ClientConfigThresholdDTORetriever> jVar, j<DisneyLocationEventLogger> jVar2) {
        return new LocationRegionsStorageModule_ProvideActiveConfigThresholdRetrieverFactory(locationRegionsStorageModule, jVar, jVar2);
    }

    public static ActiveConfigThresholdManager provideActiveConfigThresholdRetriever(LocationRegionsStorageModule locationRegionsStorageModule, ClientConfigThresholdDTORetriever clientConfigThresholdDTORetriever, DisneyLocationEventLogger disneyLocationEventLogger) {
        return (ActiveConfigThresholdManager) i.e(locationRegionsStorageModule.provideActiveConfigThresholdRetriever(clientConfigThresholdDTORetriever, disneyLocationEventLogger));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActiveConfigThresholdManager m419get() {
        return provideActiveConfigThresholdRetriever(this.module, (ClientConfigThresholdDTORetriever) this.clientConfigThresholdDTORetrieverProvider.get(), (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get());
    }
}
