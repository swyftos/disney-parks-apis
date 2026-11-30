package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.battery.BatteryInfo;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ActiveClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigThresholdDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.retriever.ClientConfigThresholdDTORetriever;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEvent;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/ActiveConfigThresholdManager;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "configRetriever", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/retriever/ClientConfigThresholdDTORetriever;", "disneyLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/retriever/ClientConfigThresholdDTORetriever;Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;)V", "activeConfigThreshold", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigThresholdDTO;", "getActiveConfigThreshold", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ActiveClientConfigThresholdDTO;", "batteryInfo", "Lcom/disney/wdpro/locationservices/location_core/battery/BatteryInfo;", "activeRemoteConfig", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/remote_config/model/ClientConfigDTO;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActiveConfigThresholdManager {

    @Nullable
    private ClientConfigThresholdDTO activeConfigThreshold;

    @NotNull
    private final ClientConfigThresholdDTORetriever configRetriever;

    @NotNull
    private final DisneyLocationEventLogger disneyLocationEventLogger;

    @Inject
    public ActiveConfigThresholdManager(@NotNull ClientConfigThresholdDTORetriever clientConfigThresholdDTORetriever, @NotNull DisneyLocationEventLogger disneyLocationEventLogger) {
        Intrinsics.checkNotNullParameter(clientConfigThresholdDTORetriever, "configRetriever");
        Intrinsics.checkNotNullParameter(disneyLocationEventLogger, "disneyLocationEventLogger");
        this.configRetriever = clientConfigThresholdDTORetriever;
        this.disneyLocationEventLogger = disneyLocationEventLogger;
    }

    @Nullable
    public final ActiveClientConfigThresholdDTO getActiveConfigThreshold(@NotNull BatteryInfo batteryInfo, @Nullable ClientConfigDTO activeRemoteConfig) {
        Intrinsics.checkNotNullParameter(batteryInfo, "batteryInfo");
        if (activeRemoteConfig == null) {
            return null;
        }
        ClientConfigThresholdDTO clientConfigThresholdDTO = this.configRetriever.getClientConfigThresholdDTO(batteryInfo, activeRemoteConfig);
        if (Intrinsics.areEqual(this.activeConfigThreshold, clientConfigThresholdDTO)) {
            return new ActiveClientConfigThresholdDTO(false, clientConfigThresholdDTO);
        }
        this.activeConfigThreshold = clientConfigThresholdDTO;
        this.disneyLocationEventLogger.logEvent(new DisneyLocationEvent.OnBatteryThresholdChanged(clientConfigThresholdDTO));
        return new ActiveClientConfigThresholdDTO(true, clientConfigThresholdDTO);
    }
}
