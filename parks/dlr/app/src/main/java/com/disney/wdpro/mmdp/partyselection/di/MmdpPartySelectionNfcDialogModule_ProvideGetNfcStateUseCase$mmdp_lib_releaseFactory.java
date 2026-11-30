package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionNfcDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory implements e<MmdpGetNfcStateUseCase> {
    private final j<MmdpDeviceNfcCharacteristics> deviceNfcCharacteristicsProvider;
    private final MmdpPartySelectionNfcDialogModule module;

    private MmdpPartySelectionNfcDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<MmdpDeviceNfcCharacteristics> jVar) {
        this.module = mmdpPartySelectionNfcDialogModule;
        this.deviceNfcCharacteristicsProvider = jVar;
    }

    public static MmdpPartySelectionNfcDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory create(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<MmdpDeviceNfcCharacteristics> jVar) {
        return new MmdpPartySelectionNfcDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory(mmdpPartySelectionNfcDialogModule, jVar);
    }

    public static MmdpGetNfcStateUseCase provideGetNfcStateUseCase$mmdp_lib_release(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, MmdpDeviceNfcCharacteristics mmdpDeviceNfcCharacteristics) {
        return (MmdpGetNfcStateUseCase) i.e(mmdpPartySelectionNfcDialogModule.provideGetNfcStateUseCase$mmdp_lib_release(mmdpDeviceNfcCharacteristics));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGetNfcStateUseCase m280get() {
        return provideGetNfcStateUseCase$mmdp_lib_release(this.module, (MmdpDeviceNfcCharacteristics) this.deviceNfcCharacteristicsProvider.get());
    }
}
