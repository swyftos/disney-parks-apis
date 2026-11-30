package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeGetMagicBandPlusDetailsUseCase> {
    private final HawkeyeManageMagicBandPlusUseCaseModule module;

    private HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        this.module = hawkeyeManageMagicBandPlusUseCaseModule;
    }

    @Override // javax.inject.Provider
    public HawkeyeGetMagicBandPlusDetailsUseCase get() {
        return provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release(this.module);
    }

    public static HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory create(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        return new HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory(hawkeyeManageMagicBandPlusUseCaseModule);
    }

    public static HawkeyeGetMagicBandPlusDetailsUseCase provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        return (HawkeyeGetMagicBandPlusDetailsUseCase) Preconditions.checkNotNullFromProvides(hawkeyeManageMagicBandPlusUseCaseModule.provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release());
    }
}
