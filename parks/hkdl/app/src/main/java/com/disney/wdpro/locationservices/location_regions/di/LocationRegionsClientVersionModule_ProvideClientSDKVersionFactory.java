package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
    public LocationServicesSDKClientVersion m390get() {
        return provideClientSDKVersion(this.module);
    }
}
