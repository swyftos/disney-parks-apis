package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.ma_auth.SwidSanitizer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory implements e<SwidSanitizer> {
    private final LocationRegionsAuthAdditionsModule module;

    private LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule) {
        this.module = locationRegionsAuthAdditionsModule;
    }

    public static LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory create(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule) {
        return new LocationRegionsAuthAdditionsModule_ProvideSwidSanitizerFactory(locationRegionsAuthAdditionsModule);
    }

    public static SwidSanitizer provideSwidSanitizer(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule) {
        return (SwidSanitizer) i.e(locationRegionsAuthAdditionsModule.provideSwidSanitizer());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SwidSanitizer m127get() {
        return provideSwidSanitizer(this.module);
    }
}
