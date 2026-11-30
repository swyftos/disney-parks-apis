package com.disney.wdpro.locationservices.location_regions.di;

import dl0.e;
import dl0.i;
import dl0.j;
import nx.a;
import nx.b;
import nx.c;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory implements e<a> {
    private final j<b> magicAccessAuthProvider;
    private final LocationRegionsAuthAdditionsModule module;
    private final j<c> swidSanitizerProvider;

    private LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule, j<b> jVar, j<c> jVar2) {
        this.module = locationRegionsAuthAdditionsModule;
        this.magicAccessAuthProvider = jVar;
        this.swidSanitizerProvider = jVar2;
    }

    public static LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory create(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule, j<b> jVar, j<c> jVar2) {
        return new LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory(locationRegionsAuthAdditionsModule, jVar, jVar2);
    }

    public static a provideDisneyMagicAuth(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule, b bVar, c cVar) {
        return (a) i.e(locationRegionsAuthAdditionsModule.provideDisneyMagicAuth(bVar, cVar));
    }

    public a get() {
        return provideDisneyMagicAuth(this.module, (b) this.magicAccessAuthProvider.get(), (c) this.swidSanitizerProvider.get());
    }
}
