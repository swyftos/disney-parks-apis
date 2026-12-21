package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeConnectToRetryUseCase_Factory implements Factory<HawkeyeConnectToRetryUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;

    private HawkeyeConnectToRetryUseCase_Factory(Provider<HawkeyeHeadless> provider) {
        this.headlessApiProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeConnectToRetryUseCase m1005get() {
        return newInstance((HawkeyeHeadless) this.headlessApiProvider.get());
    }

    public static HawkeyeConnectToRetryUseCase_Factory create(Provider<HawkeyeHeadless> provider) {
        return new HawkeyeConnectToRetryUseCase_Factory(provider);
    }

    public static HawkeyeConnectToRetryUseCase newInstance(HawkeyeHeadless hawkeyeHeadless) {
        return new HawkeyeConnectToRetryUseCase(hawkeyeHeadless);
    }
}
