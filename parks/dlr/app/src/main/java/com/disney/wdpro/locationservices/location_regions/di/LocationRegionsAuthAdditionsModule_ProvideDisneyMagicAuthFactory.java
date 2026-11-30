package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import com.disney.wdpro.ma_auth.SwidSanitizer;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory implements e<DisneyMagicAccessAuth> {
    private final j<DisneyMagicAccessAuthProvider> magicAccessAuthProvider;
    private final LocationRegionsAuthAdditionsModule module;
    private final j<SwidSanitizer> swidSanitizerProvider;

    private LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule, j<DisneyMagicAccessAuthProvider> jVar, j<SwidSanitizer> jVar2) {
        this.module = locationRegionsAuthAdditionsModule;
        this.magicAccessAuthProvider = jVar;
        this.swidSanitizerProvider = jVar2;
    }

    public static LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory create(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule, j<DisneyMagicAccessAuthProvider> jVar, j<SwidSanitizer> jVar2) {
        return new LocationRegionsAuthAdditionsModule_ProvideDisneyMagicAuthFactory(locationRegionsAuthAdditionsModule, jVar, jVar2);
    }

    public static DisneyMagicAccessAuth provideDisneyMagicAuth(LocationRegionsAuthAdditionsModule locationRegionsAuthAdditionsModule, DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, SwidSanitizer swidSanitizer) {
        return (DisneyMagicAccessAuth) i.e(locationRegionsAuthAdditionsModule.provideDisneyMagicAuth(disneyMagicAccessAuthProvider, swidSanitizer));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyMagicAccessAuth m126get() {
        return provideDisneyMagicAuth(this.module, (DisneyMagicAccessAuthProvider) this.magicAccessAuthProvider.get(), (SwidSanitizer) this.swidSanitizerProvider.get());
    }
}
