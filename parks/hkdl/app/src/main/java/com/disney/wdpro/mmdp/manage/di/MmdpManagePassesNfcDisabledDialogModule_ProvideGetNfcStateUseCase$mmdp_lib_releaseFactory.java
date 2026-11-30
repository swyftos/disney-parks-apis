package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesNfcDisabledDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory implements e<MmdpGetNfcStateUseCase> {
    private final j<MmdpDeviceNfcCharacteristics> deviceNfcCharacteristicsProvider;
    private final MmdpManagePassesNfcDisabledDialogModule module;

    private MmdpManagePassesNfcDisabledDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<MmdpDeviceNfcCharacteristics> jVar) {
        this.module = mmdpManagePassesNfcDisabledDialogModule;
        this.deviceNfcCharacteristicsProvider = jVar;
    }

    public static MmdpManagePassesNfcDisabledDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory create(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<MmdpDeviceNfcCharacteristics> jVar) {
        return new MmdpManagePassesNfcDisabledDialogModule_ProvideGetNfcStateUseCase$mmdp_lib_releaseFactory(mmdpManagePassesNfcDisabledDialogModule, jVar);
    }

    public static MmdpGetNfcStateUseCase provideGetNfcStateUseCase$mmdp_lib_release(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, MmdpDeviceNfcCharacteristics mmdpDeviceNfcCharacteristics) {
        return (MmdpGetNfcStateUseCase) i.e(mmdpManagePassesNfcDisabledDialogModule.provideGetNfcStateUseCase$mmdp_lib_release(mmdpDeviceNfcCharacteristics));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGetNfcStateUseCase m244get() {
        return provideGetNfcStateUseCase$mmdp_lib_release(this.module, (MmdpDeviceNfcCharacteristics) this.deviceNfcCharacteristicsProvider.get());
    }
}
