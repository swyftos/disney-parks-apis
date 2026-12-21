package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory implements Factory<Integer> {
    private final HawkeyeAssetsModule module;

    private HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory(HawkeyeAssetsModule hawkeyeAssetsModule) {
        this.module = hawkeyeAssetsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m969get() {
        return Integer.valueOf(this.module.provideDefaultPeptasiaIconColor$dcl_magicband_plus_release());
    }

    public static HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory create(HawkeyeAssetsModule hawkeyeAssetsModule) {
        return new HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory(hawkeyeAssetsModule);
    }
}
