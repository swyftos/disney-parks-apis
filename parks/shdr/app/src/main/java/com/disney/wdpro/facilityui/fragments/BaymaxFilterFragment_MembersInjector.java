package com.disney.wdpro.facilityui.fragments;

import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaymaxFilterFragment_MembersInjector implements MembersInjector {
    private final Provider<FacilityConfig> facilityConfigProvider;

    public BaymaxFilterFragment_MembersInjector(Provider<FacilityConfig> provider) {
        this.facilityConfigProvider = provider;
    }

    public static MembersInjector create(Provider<FacilityConfig> provider) {
        return new BaymaxFilterFragment_MembersInjector(provider);
    }

    public static void injectFacilityConfig(BaymaxFilterFragment baymaxFilterFragment, FacilityConfig facilityConfig) {
        baymaxFilterFragment.facilityConfig = facilityConfig;
    }

    public void injectMembers(BaymaxFilterFragment baymaxFilterFragment) {
        injectFacilityConfig(baymaxFilterFragment, this.facilityConfigProvider.get());
    }
}
