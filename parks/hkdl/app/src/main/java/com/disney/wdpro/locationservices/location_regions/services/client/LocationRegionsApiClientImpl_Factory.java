package com.disney.wdpro.locationservices.location_regions.services.client;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.services.controllers.ControllerConfiguration;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsApiClientImpl_Factory implements e<LocationRegionsApiClientImpl> {
    private final j<ControllerConfiguration> configProvider;
    private final j<h> decoderProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<com.disney.wdpro.httpclient.j> encoderProvider;
    private final j<LocationRegionsEnvironment> environmentProvider;
    private final j<l> httpApiClientProvider;
    private final j<w> interceptorProvider;
    private final j<LocationServicesSDKClientVersion> sdkClientVersionProvider;

    private LocationRegionsApiClientImpl_Factory(j<l> jVar, j<LocationRegionsEnvironment> jVar2, j<h> jVar3, j<com.disney.wdpro.httpclient.j> jVar4, j<DeviceTime> jVar5, j<w> jVar6, j<LocationServicesSDKClientVersion> jVar7, j<ControllerConfiguration> jVar8) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.decoderProvider = jVar3;
        this.encoderProvider = jVar4;
        this.deviceTimeProvider = jVar5;
        this.interceptorProvider = jVar6;
        this.sdkClientVersionProvider = jVar7;
        this.configProvider = jVar8;
    }

    public static LocationRegionsApiClientImpl_Factory create(j<l> jVar, j<LocationRegionsEnvironment> jVar2, j<h> jVar3, j<com.disney.wdpro.httpclient.j> jVar4, j<DeviceTime> jVar5, j<w> jVar6, j<LocationServicesSDKClientVersion> jVar7, j<ControllerConfiguration> jVar8) {
        return new LocationRegionsApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static LocationRegionsApiClientImpl newInstance(l lVar, LocationRegionsEnvironment locationRegionsEnvironment, h hVar, com.disney.wdpro.httpclient.j jVar, DeviceTime deviceTime, w wVar, LocationServicesSDKClientVersion locationServicesSDKClientVersion, ControllerConfiguration controllerConfiguration) {
        return new LocationRegionsApiClientImpl(lVar, locationRegionsEnvironment, hVar, jVar, deviceTime, wVar, locationServicesSDKClientVersion, controllerConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsApiClientImpl m449get() {
        return newInstance((l) this.httpApiClientProvider.get(), (LocationRegionsEnvironment) this.environmentProvider.get(), (h) this.decoderProvider.get(), (com.disney.wdpro.httpclient.j) this.encoderProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (w) this.interceptorProvider.get(), (LocationServicesSDKClientVersion) this.sdkClientVersionProvider.get(), (ControllerConfiguration) this.configProvider.get());
    }
}
