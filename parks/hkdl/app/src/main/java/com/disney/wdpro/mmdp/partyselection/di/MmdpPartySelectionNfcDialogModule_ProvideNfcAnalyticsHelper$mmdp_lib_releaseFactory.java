package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory implements e<MmdpNfcDisabledDialogAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final MmdpPartySelectionNfcDialogModule module;

    private MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<qm.j> jVar) {
        this.module = mmdpPartySelectionNfcDialogModule;
        this.analyticsHelperProvider = jVar;
    }

    public static MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory create(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<qm.j> jVar) {
        return new MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(mmdpPartySelectionNfcDialogModule, jVar);
    }

    public static MmdpNfcDisabledDialogAnalyticsHelper provideNfcAnalyticsHelper$mmdp_lib_release(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, qm.j jVar) {
        return (MmdpNfcDisabledDialogAnalyticsHelper) i.e(mmdpPartySelectionNfcDialogModule.provideNfcAnalyticsHelper$mmdp_lib_release(jVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpNfcDisabledDialogAnalyticsHelper m281get() {
        return provideNfcAnalyticsHelper$mmdp_lib_release(this.module, (qm.j) this.analyticsHelperProvider.get());
    }
}
