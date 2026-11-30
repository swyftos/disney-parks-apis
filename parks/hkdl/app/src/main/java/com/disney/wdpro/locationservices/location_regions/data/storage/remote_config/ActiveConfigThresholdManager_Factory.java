package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config;

import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.retriever.ClientConfigThresholdDTORetriever;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ActiveConfigThresholdManager_Factory implements e<ActiveConfigThresholdManager> {
    private final j<ClientConfigThresholdDTORetriever> configRetrieverProvider;
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;

    private ActiveConfigThresholdManager_Factory(j<ClientConfigThresholdDTORetriever> jVar, j<DisneyLocationEventLogger> jVar2) {
        this.configRetrieverProvider = jVar;
        this.disneyLocationEventLoggerProvider = jVar2;
    }

    public static ActiveConfigThresholdManager_Factory create(j<ClientConfigThresholdDTORetriever> jVar, j<DisneyLocationEventLogger> jVar2) {
        return new ActiveConfigThresholdManager_Factory(jVar, jVar2);
    }

    public static ActiveConfigThresholdManager newInstance(ClientConfigThresholdDTORetriever clientConfigThresholdDTORetriever, DisneyLocationEventLogger disneyLocationEventLogger) {
        return new ActiveConfigThresholdManager(clientConfigThresholdDTORetriever, disneyLocationEventLogger);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActiveConfigThresholdManager m375get() {
        return newInstance((ClientConfigThresholdDTORetriever) this.configRetrieverProvider.get(), (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get());
    }
}
