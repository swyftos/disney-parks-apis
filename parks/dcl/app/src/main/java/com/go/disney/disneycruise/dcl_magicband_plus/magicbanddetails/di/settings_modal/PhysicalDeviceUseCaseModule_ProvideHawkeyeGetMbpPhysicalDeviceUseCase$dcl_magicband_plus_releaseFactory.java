package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.settings_modal;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.usecase.HawkeyeGetMbpPhysicalDeviceUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeGetMbpPhysicalDeviceUseCase> {
    private final Provider<HawkeyeHeadless> headlessApiProvider;
    private final PhysicalDeviceUseCaseModule module;

    private PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory(PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, Provider<HawkeyeHeadless> provider) {
        this.module = physicalDeviceUseCaseModule;
        this.headlessApiProvider = provider;
    }

    @Override // javax.inject.Provider
    public HawkeyeGetMbpPhysicalDeviceUseCase get() {
        return provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release(this.module, this.headlessApiProvider.get());
    }

    public static PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory create(PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, Provider<HawkeyeHeadless> provider) {
        return new PhysicalDeviceUseCaseModule_ProvideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_releaseFactory(physicalDeviceUseCaseModule, provider);
    }

    public static HawkeyeGetMbpPhysicalDeviceUseCase provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release(PhysicalDeviceUseCaseModule physicalDeviceUseCaseModule, HawkeyeHeadless hawkeyeHeadless) {
        return (HawkeyeGetMbpPhysicalDeviceUseCase) Preconditions.checkNotNullFromProvides(physicalDeviceUseCaseModule.provideHawkeyeGetMbpPhysicalDeviceUseCase$dcl_magicband_plus_release(hawkeyeHeadless));
    }
}
