package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_holders;

import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractorImpl;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolder;
import com.disney.wdpro.locationservices.location_regions.services.enums.Source;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfig;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigAccuracy;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigDevice;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigQueue;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientConfigThreshold;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicy;
import com.disney.wdpro.locationservices.location_regions.services.models.remote_config.ClientMonitoringPolicyPrecision;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_holders/GenericDefaultRemoteConfigHolder;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/DefaultRemoteConfigHolder;", "source", "Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;", "deviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/enums/Source;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;)V", "getDefaultRemoteConfig", "Lcom/disney/wdpro/locationservices/location_regions/services/models/remote_config/ClientConfig;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenericDefaultRemoteConfigHolder implements DefaultRemoteConfigHolder {

    @NotNull
    private final DeviceInfo deviceInfo;

    @NotNull
    private final Source source;

    public GenericDefaultRemoteConfigHolder(@NotNull Source source, @NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.source = source;
        this.deviceInfo = deviceInfo;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.DefaultRemoteConfigHolder
    @NotNull
    public ClientConfig getDefaultRemoteConfig() {
        String deviceId = this.deviceInfo.getDeviceId();
        Source source = this.source;
        String manufacturer = this.deviceInfo.getManufacturer();
        Intrinsics.checkNotNullExpressionValue(manufacturer, "<get-manufacturer>(...)");
        String model = this.deviceInfo.getModel();
        Intrinsics.checkNotNullExpressionValue(model, "<get-model>(...)");
        ClientConfigDevice clientConfigDevice = new ClientConfigDevice(manufacturer, model, this.deviceInfo.getOS(), this.deviceInfo.getPlatform(), this.deviceInfo.getVersion());
        Integer numValueOf = Integer.valueOf(ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE);
        ClientConfigQueue clientConfigQueue = new ClientConfigQueue(120, 10, 86400, ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE);
        ClientConfigAccuracy clientConfigAccuracy = ClientConfigAccuracy.HIGH_ACCURACY;
        ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision = ClientMonitoringPolicyPrecision.HIGH;
        ClientMonitoringPolicy clientMonitoringPolicy = new ClientMonitoringPolicy(clientMonitoringPolicyPrecision, 200, 40, 30);
        ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision2 = ClientMonitoringPolicyPrecision.LOW;
        ClientMonitoringPolicy clientMonitoringPolicy2 = new ClientMonitoringPolicy(clientMonitoringPolicyPrecision2, null, ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE, GetMyPlansTtlInteractorImpl.VQ_TTL_VALUE);
        ClientMonitoringPolicy clientMonitoringPolicy3 = new ClientMonitoringPolicy(clientMonitoringPolicyPrecision2, 10000, 10000, 21600);
        ClientMonitoringPolicyPrecision clientMonitoringPolicyPrecision3 = ClientMonitoringPolicyPrecision.MEDIUM;
        return new ClientConfig(CollectionsKt.listOf(new ClientConfigThreshold[]{new ClientConfigThreshold(0.5d, "normal", clientConfigAccuracy, clientMonitoringPolicy, GetMyPlansTtlInteractorImpl.VQ_TTL_VALUE, clientMonitoringPolicy2, clientMonitoringPolicyPrecision2, CollectionsKt.listOf(new ClientMonitoringPolicy[]{clientMonitoringPolicy3, new ClientMonitoringPolicy(clientMonitoringPolicyPrecision3, 500, ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE, GetMyPlansTtlInteractorImpl.VQ_TTL_VALUE), new ClientMonitoringPolicy(clientMonitoringPolicyPrecision, 150, 20, 30)})), new ClientConfigThreshold(0.3d, "reduced-power", ClientConfigAccuracy.NORMAL_ACCURACY, new ClientMonitoringPolicy(clientMonitoringPolicyPrecision, numValueOf, 160, 120), GetMyPlansTtlInteractorImpl.VQ_TTL_VALUE, new ClientMonitoringPolicy(clientMonitoringPolicyPrecision2, null, ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE, 900), clientMonitoringPolicyPrecision2, CollectionsKt.listOf(new ClientMonitoringPolicy[]{new ClientMonitoringPolicy(clientMonitoringPolicyPrecision2, 10000, 10000, 21600), new ClientMonitoringPolicy(clientMonitoringPolicyPrecision3, 500, ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE, GetMyPlansTtlInteractorImpl.VQ_TTL_VALUE), new ClientMonitoringPolicy(clientMonitoringPolicyPrecision, 150, 20, 30)})), new ClientConfigThreshold(0.0d, "low-power", ClientConfigAccuracy.LOW_ACCURACY, new ClientMonitoringPolicy(clientMonitoringPolicyPrecision, numValueOf, 160, -1), 900, new ClientMonitoringPolicy(clientMonitoringPolicyPrecision2, null, ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE, -1), clientMonitoringPolicyPrecision2, CollectionsKt.listOf(new ClientMonitoringPolicy[]{new ClientMonitoringPolicy(clientMonitoringPolicyPrecision2, 10000, 10000, 21600), new ClientMonitoringPolicy(clientMonitoringPolicyPrecision3, 500, ItineraryCacheApiClient.GENIE_FEATURE_NOT_AVAILABLE, GetMyPlansTtlInteractorImpl.VQ_TTL_VALUE), new ClientMonitoringPolicy(clientMonitoringPolicyPrecision, 150, 20, 30)}))}), clientConfigDevice, true, deviceId, clientConfigQueue, source, null);
    }
}
