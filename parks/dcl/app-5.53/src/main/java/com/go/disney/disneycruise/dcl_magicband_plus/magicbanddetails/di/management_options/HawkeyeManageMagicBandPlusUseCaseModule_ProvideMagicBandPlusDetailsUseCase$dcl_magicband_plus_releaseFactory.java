package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.media.mbp.usecase.HawkeyeGetMagicBandPlusDetailsUseCase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeGetMagicBandPlusDetailsUseCase> {
    private final HawkeyeManageMagicBandPlusUseCaseModule module;

    private HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        this.module = hawkeyeManageMagicBandPlusUseCaseModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeGetMagicBandPlusDetailsUseCase m982get() {
        return provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release(this.module);
    }

    public static HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory create(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        return new HawkeyeManageMagicBandPlusUseCaseModule_ProvideMagicBandPlusDetailsUseCase$dcl_magicband_plus_releaseFactory(hawkeyeManageMagicBandPlusUseCaseModule);
    }

    public static HawkeyeGetMagicBandPlusDetailsUseCase provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release(HawkeyeManageMagicBandPlusUseCaseModule hawkeyeManageMagicBandPlusUseCaseModule) {
        return (HawkeyeGetMagicBandPlusDetailsUseCase) Preconditions.checkNotNullFromProvides(hawkeyeManageMagicBandPlusUseCaseModule.provideMagicBandPlusDetailsUseCase$dcl_magicband_plus_release());
    }
}
