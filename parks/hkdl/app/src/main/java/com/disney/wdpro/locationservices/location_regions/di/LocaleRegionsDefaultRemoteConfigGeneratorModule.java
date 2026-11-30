package com.disney.wdpro.locationservices.location_regions.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProviderImpl;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorDataMapper;
import com.disney.wdpro.locationservices.location_regions.services.client.remote_config.default_config_generator.DefaultRemoteConfigGeneratorServices;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0005H\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocaleRegionsDefaultRemoteConfigGeneratorModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "provideDefaultRemoteConfigHolderProvider", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProvider;", "deviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "provideDefaultRemoteConfigGeneratorDataMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorDataMapper;", "provideDefaultRemoteConfigGeneratorData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorData;", "holderProvider", "mapper", "provideDefaultRemoteConfigGenerator", "Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/default_config_generator/DefaultRemoteConfigGeneratorServices;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocaleRegionsDefaultRemoteConfigGeneratorModule {
    @Singleton
    public final DefaultRemoteConfigGeneratorServices provideDefaultRemoteConfigGenerator(DefaultRemoteConfigHolderProvider holderProvider) {
        Intrinsics.checkNotNullParameter(holderProvider, "holderProvider");
        return new DefaultRemoteConfigGeneratorServices(holderProvider);
    }

    @Singleton
    public final DefaultRemoteConfigGeneratorData provideDefaultRemoteConfigGeneratorData(DefaultRemoteConfigHolderProvider holderProvider, DefaultRemoteConfigGeneratorDataMapper mapper) {
        Intrinsics.checkNotNullParameter(holderProvider, "holderProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new DefaultRemoteConfigGeneratorData(holderProvider, mapper);
    }

    @Singleton
    public final DefaultRemoteConfigGeneratorDataMapper provideDefaultRemoteConfigGeneratorDataMapper() {
        return new DefaultRemoteConfigGeneratorDataMapper();
    }

    @Singleton
    public final DefaultRemoteConfigHolderProvider provideDefaultRemoteConfigHolderProvider(DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return new DefaultRemoteConfigHolderProviderImpl(deviceInfo);
    }
}
