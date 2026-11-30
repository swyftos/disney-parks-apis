package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator;

import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DefaultRemoteConfigGeneratorData_Factory implements e<DefaultRemoteConfigGeneratorData> {
    private final j<DefaultRemoteConfigHolderProvider> holderProvider;
    private final j<DataMapper<ClientConfig, ClientConfigData>> mapperProvider;

    private DefaultRemoteConfigGeneratorData_Factory(j<DefaultRemoteConfigHolderProvider> jVar, j<DataMapper<ClientConfig, ClientConfigData>> jVar2) {
        this.holderProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static DefaultRemoteConfigGeneratorData_Factory create(j<DefaultRemoteConfigHolderProvider> jVar, j<DataMapper<ClientConfig, ClientConfigData>> jVar2) {
        return new DefaultRemoteConfigGeneratorData_Factory(jVar, jVar2);
    }

    public static DefaultRemoteConfigGeneratorData newInstance(DefaultRemoteConfigHolderProvider defaultRemoteConfigHolderProvider, DataMapper<ClientConfig, ClientConfigData> dataMapper) {
        return new DefaultRemoteConfigGeneratorData(defaultRemoteConfigHolderProvider, dataMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultRemoteConfigGeneratorData m379get() {
        return newInstance((DefaultRemoteConfigHolderProvider) this.holderProvider.get(), (DataMapper) this.mapperProvider.get());
    }
}
