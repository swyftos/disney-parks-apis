package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogViewModel;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionNfcDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory implements e<MmdpNfcDisabledDialogViewModel> {
    private final j<MmdpGetNfcStateUseCase> getNfcStateUseCaseProvider;
    private final MmdpPartySelectionNfcDialogModule module;
    private final j<MmdpNfcDisabledDialogAnalyticsHelper> nfcDialogAnalyticsHelperProvider;
    private final j<MmdpNfcDisabledAlertEligibilityRepository> nfcDisabledAlertEligibilityRepositoryProvider;

    private MmdpPartySelectionNfcDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<MmdpNfcDisabledDialogAnalyticsHelper> jVar, j<MmdpGetNfcStateUseCase> jVar2, j<MmdpNfcDisabledAlertEligibilityRepository> jVar3) {
        this.module = mmdpPartySelectionNfcDialogModule;
        this.nfcDialogAnalyticsHelperProvider = jVar;
        this.getNfcStateUseCaseProvider = jVar2;
        this.nfcDisabledAlertEligibilityRepositoryProvider = jVar3;
    }

    public static MmdpPartySelectionNfcDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory create(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<MmdpNfcDisabledDialogAnalyticsHelper> jVar, j<MmdpGetNfcStateUseCase> jVar2, j<MmdpNfcDisabledAlertEligibilityRepository> jVar3) {
        return new MmdpPartySelectionNfcDialogModule_ProvideNfcDisabledDialogViewModel$mmdp_lib_releaseFactory(mmdpPartySelectionNfcDialogModule, jVar, jVar2, jVar3);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpNfcDisabledDialogViewModel m282get() {
        return this.module.provideNfcDisabledDialogViewModel$mmdp_lib_release((MmdpNfcDisabledDialogAnalyticsHelper) this.nfcDialogAnalyticsHelperProvider.get(), (MmdpGetNfcStateUseCase) this.getNfcStateUseCaseProvider.get(), (MmdpNfcDisabledAlertEligibilityRepository) this.nfcDisabledAlertEligibilityRepositoryProvider.get());
    }
}
