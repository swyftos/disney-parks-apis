package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeConnectToRetryUseCase_Factory implements Factory<HawkeyeConnectToRetryUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;

    private HawkeyeConnectToRetryUseCase_Factory(Provider<HawkeyeHeadless> provider) {
        this.headlessApiProvider = provider;
    }

    @Override // javax.inject.Provider
    public HawkeyeConnectToRetryUseCase get() {
        return newInstance(this.headlessApiProvider.get());
    }

    public static HawkeyeConnectToRetryUseCase_Factory create(Provider<HawkeyeHeadless> provider) {
        return new HawkeyeConnectToRetryUseCase_Factory(provider);
    }

    public static HawkeyeConnectToRetryUseCase newInstance(HawkeyeHeadless hawkeyeHeadless) {
        return new HawkeyeConnectToRetryUseCase(hawkeyeHeadless);
    }
}
