package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsClientVersionModule_ProvideClientSDKVersionFactory implements e<LocationServicesSDKClientVersion> {
    private final LocationRegionsClientVersionModule module;

    private LocationRegionsClientVersionModule_ProvideClientSDKVersionFactory(LocationRegionsClientVersionModule locationRegionsClientVersionModule) {
        this.module = locationRegionsClientVersionModule;
    }

    public static LocationRegionsClientVersionModule_ProvideClientSDKVersionFactory create(LocationRegionsClientVersionModule locationRegionsClientVersionModule) {
        return new LocationRegionsClientVersionModule_ProvideClientSDKVersionFactory(locationRegionsClientVersionModule);
    }

    public static LocationServicesSDKClientVersion provideClientSDKVersion(LocationRegionsClientVersionModule locationRegionsClientVersionModule) {
        return (LocationServicesSDKClientVersion) i.e(locationRegionsClientVersionModule.provideClientSDKVersion());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesSDKClientVersion m128get() {
        return provideClientSDKVersion(this.module);
    }
}
