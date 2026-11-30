package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeGetMbpWithBondedDevicesUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;
    private final HawkeyeManageMagicBandPlusUseCaseModule module;

    private HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, Provider<HawkeyeHeadless> provider) {
        this.module = hawkeyeManageMagicBandPlusUseCaseModule;
        this.headlessApiProvider = provider;
    }

    @Override // javax.inject.Provider
    public HawkeyeGetMbpWithBondedDevicesUseCase get() {
        return provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release(this.module, this.headlessApiProvider.get());
    }

    public static HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory create(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, Provider<HawkeyeHeadless> provider) {
        return new HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory(hawkeyeManageMagicBandPlusUseCaseModule, provider);
    }

    public static HawkeyeGetMbpWithBondedDevicesUseCase provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, HawkeyeHeadless hawkeyeHeadless) {
        return (HawkeyeGetMbpWithBondedDevicesUseCase) Preconditions.checkNotNullFromProvides(hawkeyeManageMagicBandPlusUseCaseModule.provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release(hawkeyeHeadless));
    }
}
