package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMbpWithBondedDevicesUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeGetMbpWithBondedDevicesUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;
    private final HawkeyeManageMagicBandPlusUseCaseModule module;

    private HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, Provider<HawkeyeHeadless> provider) {
        this.module = hawkeyeManageMagicBandPlusUseCaseModule;
        this.headlessApiProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeGetMbpWithBondedDevicesUseCase m981get() {
        return provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release(this.module, (HawkeyeHeadless) this.headlessApiProvider.get());
    }

    public static HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory create(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, Provider<HawkeyeHeadless> provider) {
        return new HawkeyeManageMagicBandPlusUseCaseModule_ProvideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_releaseFactory(hawkeyeManageMagicBandPlusUseCaseModule, provider);
    }

    public static HawkeyeGetMbpWithBondedDevicesUseCase provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule, HawkeyeHeadless hawkeyeHeadless) {
        return (HawkeyeGetMbpWithBondedDevicesUseCase) Preconditions.checkNotNullFromProvides(hawkeyeManageMagicBandPlusUseCaseModule.provideGetMbpWithBondedDevicesUseCase$dcl_magicband_plus_release(hawkeyeHeadless));
    }
}
