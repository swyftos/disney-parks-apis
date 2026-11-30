package com.disney.wdpro.locationservices.location_regions.di;

import dl0.e;
import dl0.i;
import nx.c;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory implements e<c> {
    private final LocationRegionsAuthAdditionsModule module;

    private LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule) {
        this.module = locationRegionsAuthAdditionsModule;
    }

    public static LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory create(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule) {
        return new LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory(locationRegionsAuthAdditionsModule);
    }

    public static c provideSwidSanitizer(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule) {
        return (c) i.e(locationRegionsAuthAdditionsModule.provideSwidSanitizer());
    }

    public c get() {
        return provideSwidSanitizer(this.module);
    }
}
