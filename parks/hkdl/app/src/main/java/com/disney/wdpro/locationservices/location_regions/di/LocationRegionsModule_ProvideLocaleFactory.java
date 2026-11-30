package com.disney.wdpro.locationservices.location_regions.di;

import dl0.e;
import dl0.i;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideLocaleFactory implements e<Locale> {
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideLocaleFactory(LocationRegionsModule locationRegionsModule) {
        this.module = locationRegionsModule;
    }

    public static LocationRegionsModule_ProvideLocaleFactory create(LocationRegionsModule locationRegionsModule) {
        return new LocationRegionsModule_ProvideLocaleFactory(locationRegionsModule);
    }

    public static Locale provideLocale(LocationRegionsModule locationRegionsModule) {
        return (Locale) i.e(locationRegionsModule.provideLocale());
    }

    public Locale get() {
        return provideLocale(this.module);
    }
}
