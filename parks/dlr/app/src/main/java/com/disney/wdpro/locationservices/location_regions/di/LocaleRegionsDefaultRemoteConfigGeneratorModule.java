package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProvider;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolderProviderImpl;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorDataMapper;
import com.disney.wdpro.locationservices.location_regions.services.client.remote_config.default_config_generator.DefaultRemoteConfigGeneratorServices;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0005H\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocaleRegionsDefaultRemoteConfigGeneratorModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideDefaultRemoteConfigHolderProvider", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolderProvider;", "deviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "provideDefaultRemoteConfigGeneratorDataMapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorDataMapper;", "provideDefaultRemoteConfigGeneratorData", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorData;", "holderProvider", "mapper", "provideDefaultRemoteConfigGenerator", "Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/default_config_generator/DefaultRemoteConfigGeneratorServices;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocaleRegionsDefaultRemoteConfigGeneratorModule {
    @Singleton
    @NotNull
    public final DefaultRemoteConfigGeneratorServices provideDefaultRemoteConfigGenerator(@NotNull DefaultRemoteConfigHolderProvider holderProvider) {
        Intrinsics.checkNotNullParameter(holderProvider, "holderProvider");
        return new DefaultRemoteConfigGeneratorServices(holderProvider);
    }

    @Singleton
    @NotNull
    public final DefaultRemoteConfigGeneratorData provideDefaultRemoteConfigGeneratorData(@NotNull DefaultRemoteConfigHolderProvider holderProvider, @NotNull DefaultRemoteConfigGeneratorDataMapper mapper) {
        Intrinsics.checkNotNullParameter(holderProvider, "holderProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new DefaultRemoteConfigGeneratorData(holderProvider, mapper);
    }

    @Singleton
    @NotNull
    public final DefaultRemoteConfigGeneratorDataMapper provideDefaultRemoteConfigGeneratorDataMapper() {
        return new DefaultRemoteConfigGeneratorDataMapper();
    }

    @Singleton
    @NotNull
    public final DefaultRemoteConfigHolderProvider provideDefaultRemoteConfigHolderProvider(@NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return new DefaultRemoteConfigHolderProviderImpl(deviceInfo);
    }
}
