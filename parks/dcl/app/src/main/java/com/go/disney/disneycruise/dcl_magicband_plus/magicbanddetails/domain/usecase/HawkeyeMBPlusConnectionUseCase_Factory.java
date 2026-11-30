package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeMBPlusConnectionUseCase_Factory implements Factory<HawkeyeMBPlusConnectionUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;

    private HawkeyeMBPlusConnectionUseCase_Factory(Provider<HawkeyeHeadless> provider) {
        this.headlessApiProvider = provider;
    }

    @Override // javax.inject.Provider
    public HawkeyeMBPlusConnectionUseCase get() {
        return newInstance(this.headlessApiProvider.get());
    }

    public static HawkeyeMBPlusConnectionUseCase_Factory create(Provider<HawkeyeHeadless> provider) {
        return new HawkeyeMBPlusConnectionUseCase_Factory(provider);
    }

    public static HawkeyeMBPlusConnectionUseCase newInstance(HawkeyeHeadless hawkeyeHeadless) {
        return new HawkeyeMBPlusConnectionUseCase(hawkeyeHeadless);
    }
}
