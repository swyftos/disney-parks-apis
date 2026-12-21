package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.settings_modal;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeGetMbpPhysicalDeviceUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;
    private final PhysicalDeviceUseCaseModule module;

    private PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory(PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, Provider<HawkeyeHeadless> provider) {
        this.module = physicalDeviceUseCaseModule;
        this.headlessApiProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeGetMbpPhysicalDeviceUseCase m1004get() {
        return provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release(this.module, (HawkeyeHeadless) this.headlessApiProvider.get());
    }

    public static PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory create(PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, Provider<HawkeyeHeadless> provider) {
        return new PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory(physicalDeviceUseCaseModule, provider);
    }

    public static HawkeyeGetMbpPhysicalDeviceUseCase provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release(PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, HawkeyeHeadless hawkeyeHeadless) {
        return (HawkeyeGetMbpPhysicalDeviceUseCase) Preconditions.checkNotNullFromProvides(physicalDeviceUseCaseModule.provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release(hawkeyeHeadless));
    }
}
