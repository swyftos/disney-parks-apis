package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import com.google.common.base.p;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsApiClientModule_ProvideApiClientFactory implements e<LocationRegionsApiClient> {
    private final j<p<w>> authInterceptorProvider;
    private final j<DisneyMagicAccessAuth> authProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<LocationRegionsEnvironment> environmentProvider;
    private final j<l> httpApiClientProvider;
    private final LocationRegionsApiClientModule module;
    private final j<LocationServicesSDKClientVersion> sdkClientVersionProvider;

    private LocationRegionsApiClientModule_ProvideApiClientFactory(LocationRegionsApiClientModule locationRegionsApiClientModule, j<l> jVar, j<LocationRegionsEnvironment> jVar2, j<DeviceTime> jVar3, j<p<w>> jVar4, j<DisneyMagicAccessAuth> jVar5, j<LocationServicesSDKClientVersion> jVar6) {
        this.module = locationRegionsApiClientModule;
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.deviceTimeProvider = jVar3;
        this.authInterceptorProvider = jVar4;
        this.authProvider = jVar5;
        this.sdkClientVersionProvider = jVar6;
    }

    public static LocationRegionsApiClientModule_ProvideApiClientFactory create(LocationRegionsApiClientModule locationRegionsApiClientModule, j<l> jVar, j<LocationRegionsEnvironment> jVar2, j<DeviceTime> jVar3, j<p<w>> jVar4, j<DisneyMagicAccessAuth> jVar5, j<LocationServicesSDKClientVersion> jVar6) {
        return new LocationRegionsApiClientModule_ProvideApiClientFactory(locationRegionsApiClientModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static LocationRegionsApiClient provideApiClient(LocationRegionsApiClientModule locationRegionsApiClientModule, l lVar, LocationRegionsEnvironment locationRegionsEnvironment, DeviceTime deviceTime, p<w> pVar, DisneyMagicAccessAuth disneyMagicAccessAuth, LocationServicesSDKClientVersion locationServicesSDKClientVersion) {
        return (LocationRegionsApiClient) i.e(locationRegionsApiClientModule.provideApiClient(lVar, locationRegionsEnvironment, deviceTime, pVar, disneyMagicAccessAuth, locationServicesSDKClientVersion));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsApiClient m125get() {
        return provideApiClient(this.module, (l) this.httpApiClientProvider.get(), (LocationRegionsEnvironment) this.environmentProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (p) this.authInterceptorProvider.get(), (DisneyMagicAccessAuth) this.authProvider.get(), (LocationServicesSDKClientVersion) this.sdkClientVersionProvider.get());
    }
}
