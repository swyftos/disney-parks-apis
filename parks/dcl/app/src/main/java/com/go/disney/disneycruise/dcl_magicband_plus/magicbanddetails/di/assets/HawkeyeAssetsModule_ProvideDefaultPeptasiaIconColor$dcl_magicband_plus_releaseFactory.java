package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory implements Factory<Integer> {
    private final HawkeyeAssetsModule module;

    private HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory(HawkeyeAssetsModule hawkeyeAssetsModule) {
        this.module = hawkeyeAssetsModule;
    }

    @Override // javax.inject.Provider
    public Integer get() {
        return Integer.valueOf(this.module.provideDefaultPeptasiaIconColor$dcl_magicband_plus_release());
    }

    public static HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory create(HawkeyeAssetsModule hawkeyeAssetsModule) {
        return new HawkeyeAssetsModule_ProvideDefaultPeptasiaIconColor$dcl_magicband_plus_releaseFactory(hawkeyeAssetsModule);
    }
}
