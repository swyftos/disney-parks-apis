package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.battery.BatteryInfo;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ActiveClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientMonitoringPolicyPrecisionDTO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0011H&J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/RemoteConfigManager;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "initialize", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "sourceDTO", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setRemoteConfig", "clientConfig", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "getActiveRemoteConfig", "getActiveConfigThreshold", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ActiveClientConfigThresholdDTO;", "batteryInfo", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfo;", "getMonitoringPolicyForPrecision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyDTO;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "precision", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientMonitoringPolicyPrecisionDTO;", "getOutOfRegionPolicy", "refreshRemoteConfig", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RemoteConfigManager {
    @Nullable
    ActiveClientConfigThresholdDTO getActiveConfigThreshold(@NotNull BatteryInfo batteryInfo);

    @Nullable
    ClientConfigDTO getActiveRemoteConfig();

    @Nullable
    ClientMonitoringPolicyDTO getMonitoringPolicyForPrecision(@NotNull ClientConfigThresholdDTO clientConfig, @NotNull ClientMonitoringPolicyPrecisionDTO precision);

    @Nullable
    ClientMonitoringPolicyDTO getOutOfRegionPolicy(@NotNull ClientConfigThresholdDTO clientConfig);

    @Nullable
    Object initialize(@NotNull SourceDTO sourceDTO, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object refreshRemoteConfig(@NotNull SourceDTO sourceDTO, @NotNull Continuation<? super Unit> continuation);

    void setRemoteConfig(@NotNull ClientConfigDTO clientConfig);
}
