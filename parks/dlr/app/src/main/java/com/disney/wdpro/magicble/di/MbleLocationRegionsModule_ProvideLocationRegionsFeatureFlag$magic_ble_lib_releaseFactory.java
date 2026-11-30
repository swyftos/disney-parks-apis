package com.disney.wdpro.magicble.di;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleLocationRegionsModule_ProvideLocationRegionsFeatureFlag$magic_ble_lib_releaseFactory implements e<DisneyLocationRegionFeatureFlags> {
    private final j<MbleConfigProvider> configProvider;
    private final MbleLocationRegionsModule module;

    private MbleLocationRegionsModule_ProvideLocationRegionsFeatureFlag$magic_ble_lib_releaseFactory(MbleLocationRegionsModule mbleLocationRegionsModule, j<MbleConfigProvider> jVar) {
        this.module = mbleLocationRegionsModule;
        this.configProvider = jVar;
    }

    public static MbleLocationRegionsModule_ProvideLocationRegionsFeatureFlag$magic_ble_lib_releaseFactory create(MbleLocationRegionsModule mbleLocationRegionsModule, j<MbleConfigProvider> jVar) {
        return new MbleLocationRegionsModule_ProvideLocationRegionsFeatureFlag$magic_ble_lib_releaseFactory(mbleLocationRegionsModule, jVar);
    }

    public static DisneyLocationRegionFeatureFlags provideLocationRegionsFeatureFlag$magic_ble_lib_release(MbleLocationRegionsModule mbleLocationRegionsModule, MbleConfigProvider mbleConfigProvider) {
        return (DisneyLocationRegionFeatureFlags) i.e(mbleLocationRegionsModule.provideLocationRegionsFeatureFlag$magic_ble_lib_release(mbleConfigProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationRegionFeatureFlags m19get() {
        return provideLocationRegionsFeatureFlag$magic_ble_lib_release(this.module, (MbleConfigProvider) this.configProvider.get());
    }
}
