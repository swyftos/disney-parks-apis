package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLandingFragmentModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory implements e<MmdpGetNfcStateUseCase> {
    private final j<MmdpDeviceNfcCharacteristics> deviceNfcCharacteristicsProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpDeviceNfcCharacteristics> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.deviceNfcCharacteristicsProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpDeviceNfcCharacteristics> jVar) {
        return new MmdpLandingFragmentModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static MmdpGetNfcStateUseCase provideGetNfcStateUseCase$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, MmdpDeviceNfcCharacteristics mmdpDeviceNfcCharacteristics) {
        return (MmdpGetNfcStateUseCase) i.e(mmdpLandingFragmentModule.provideGetNfcStateUseCase$mmdp_lib_release(mmdpDeviceNfcCharacteristics));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGetNfcStateUseCase m199get() {
        return provideGetNfcStateUseCase$mmdp_lib_release(this.module, (MmdpDeviceNfcCharacteristics) this.deviceNfcCharacteristicsProvider.get());
    }
}
