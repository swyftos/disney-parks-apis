package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogViewModel;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesNfcDisabledDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory implements e<MmdpNfcDisabledDialogViewModel> {
    private final j<MmdpGetNfcStateUseCase> getNfcStateUseCaseProvider;
    private final MmdpManagePassesNfcDisabledDialogModule module;
    private final j<MmdpNfcDisabledDialogAnalyticsHelper> nfcDialogAnalyticsHelperProvider;
    private final j<MmdpNfcDisabledAlertEligibilityRepository> nfcDisabledAlertEligibilityRepositoryProvider;

    private MmdpManagePassesNfcDisabledDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<MmdpNfcDisabledDialogAnalyticsHelper> jVar, j<MmdpGetNfcStateUseCase> jVar2, j<MmdpNfcDisabledAlertEligibilityRepository> jVar3) {
        this.module = mmdpManagePassesNfcDisabledDialogModule;
        this.nfcDialogAnalyticsHelperProvider = jVar;
        this.getNfcStateUseCaseProvider = jVar2;
        this.nfcDisabledAlertEligibilityRepositoryProvider = jVar3;
    }

    public static MmdpManagePassesNfcDisabledDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory create(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<MmdpNfcDisabledDialogAnalyticsHelper> jVar, j<MmdpGetNfcStateUseCase> jVar2, j<MmdpNfcDisabledAlertEligibilityRepository> jVar3) {
        return new MmdpManagePassesNfcDisabledDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory(mmdpManagePassesNfcDisabledDialogModule, jVar, jVar2, jVar3);
    }

    public static MmdpNfcDisabledDialogViewModel provideNfcDisabledDialogViewModel$mmdp_lib_release(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, MmdpNfcDisabledDialogAnalyticsHelper mmdpNfcDisabledDialogAnalyticsHelper, MmdpGetNfcStateUseCase mmdpGetNfcStateUseCase, MmdpNfcDisabledAlertEligibilityRepository mmdpNfcDisabledAlertEligibilityRepository) {
        return (MmdpNfcDisabledDialogViewModel) i.e(mmdpManagePassesNfcDisabledDialogModule.provideNfcDisabledDialogViewModel$mmdp_lib_release(mmdpNfcDisabledDialogAnalyticsHelper, mmdpGetNfcStateUseCase, mmdpNfcDisabledAlertEligibilityRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpNfcDisabledDialogViewModel m246get() {
        return provideNfcDisabledDialogViewModel$mmdp_lib_release(this.module, (MmdpNfcDisabledDialogAnalyticsHelper) this.nfcDialogAnalyticsHelperProvider.get(), (MmdpGetNfcStateUseCase) this.getNfcStateUseCaseProvider.get(), (MmdpNfcDisabledAlertEligibilityRepository) this.nfcDisabledAlertEligibilityRepositoryProvider.get());
    }
}
