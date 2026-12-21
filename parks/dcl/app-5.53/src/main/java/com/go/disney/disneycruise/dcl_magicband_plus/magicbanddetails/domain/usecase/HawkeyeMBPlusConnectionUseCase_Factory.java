package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMBPlusConnectionUseCase_Factory implements Factory<HawkeyeMBPlusConnectionUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;

    private HawkeyeMBPlusConnectionUseCase_Factory(Provider<HawkeyeHeadless> provider) {
        this.headlessApiProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeMBPlusConnectionUseCase m1007get() {
        return newInstance((HawkeyeHeadless) this.headlessApiProvider.get());
    }

    public static HawkeyeMBPlusConnectionUseCase_Factory create(Provider<HawkeyeHeadless> provider) {
        return new HawkeyeMBPlusConnectionUseCase_Factory(provider);
    }

    public static HawkeyeMBPlusConnectionUseCase newInstance(HawkeyeHeadless hawkeyeHeadless) {
        return new HawkeyeMBPlusConnectionUseCase(hawkeyeHeadless);
    }
}
