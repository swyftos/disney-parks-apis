package com.disney.wdpro.locationservices.location_regions.services.client;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.services.client.input_resource.InputResource;
import com.disney.wdpro.locationservices.location_regions.services.client.input_resource.InputResourceImpl;
import com.disney.wdpro.locationservices.location_regions.services.client.region_resource.RegionResource;
import com.disney.wdpro.locationservices.location_regions.services.client.region_resource.RegionResourceImpl;
import com.disney.wdpro.locationservices.location_regions.services.client.remote_config.RemoteConfigurationResource;
import com.disney.wdpro.locationservices.location_regions.services.client.remote_config.RemoteConfigurationResourceImpl;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import com.google.android.gms.vision.barcode.Barcode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010\u0018\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0014\u0010\u001b\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClientImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "environment", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/httpclient/w;", "interceptor", "Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;", "sdkClientVersion", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;Lcom/disney/wdpro/httpclient/w;Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResource;", "inputResource", "()Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResource;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResource;", "regionResource", "()Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResource;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResource;", "remoteConfigurationResource", "()Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResource;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/input_resource/InputResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/region_resource/RegionResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResourceImpl;", "Lcom/disney/wdpro/locationservices/location_regions/services/client/remote_config/RemoteConfigurationResourceImpl;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsApiClientImpl implements LocationRegionsApiClient {

    @NotNull
    private final InputResourceImpl inputResource;

    @NotNull
    private final RegionResourceImpl regionResource;

    @NotNull
    private final RemoteConfigurationResourceImpl remoteConfigurationResource;

    @Inject
    public LocationRegionsApiClientImpl(@NotNull l lVar, @NotNull LocationRegionsEnvironment locationRegionsEnvironment, @NotNull h hVar, @NotNull j jVar, @NotNull DeviceTime deviceTime, @NotNull w wVar, @NotNull LocationServicesSDKClientVersion locationServicesSDKClientVersion, @NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(locationRegionsEnvironment, "environment");
        Intrinsics.checkNotNullParameter(hVar, "decoder");
        Intrinsics.checkNotNullParameter(jVar, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(wVar, "interceptor");
        Intrinsics.checkNotNullParameter(locationServicesSDKClientVersion, "sdkClientVersion");
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.inputResource = new InputResourceImpl(controllerConfiguration);
        this.regionResource = new RegionResourceImpl(controllerConfiguration, deviceTime);
        this.remoteConfigurationResource = new RemoteConfigurationResourceImpl(controllerConfiguration);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient
    @NotNull
    public InputResource inputResource() {
        return this.inputResource;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient
    @NotNull
    public RegionResource regionResource() {
        return this.regionResource;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient
    @NotNull
    public RemoteConfigurationResource remoteConfigurationResource() {
        return this.remoteConfigurationResource;
    }

    public /* synthetic */ LocationRegionsApiClientImpl(l lVar, LocationRegionsEnvironment locationRegionsEnvironment, h hVar, j jVar, DeviceTime deviceTime, w wVar, LocationServicesSDKClientVersion locationServicesSDKClientVersion, ControllerConfiguration controllerConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ControllerConfiguration controllerConfiguration2;
        l lVar2;
        if ((i & Barcode.ITF) != 0) {
            lVar2 = lVar;
            controllerConfiguration2 = new ControllerConfiguration(locationRegionsEnvironment, lVar2, hVar, jVar, deviceTime, wVar, locationServicesSDKClientVersion);
        } else {
            controllerConfiguration2 = controllerConfiguration;
            lVar2 = lVar;
        }
        this(lVar2, locationRegionsEnvironment, hVar, jVar, deviceTime, wVar, locationServicesSDKClientVersion, controllerConfiguration2);
    }
}
