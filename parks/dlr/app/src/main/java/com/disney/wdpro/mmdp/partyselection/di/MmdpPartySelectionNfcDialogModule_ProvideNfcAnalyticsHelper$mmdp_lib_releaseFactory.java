package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory implements e<MmdpNfcDisabledDialogAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final MmdpPartySelectionNfcDialogModule module;

    private MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<k> jVar) {
        this.module = mmdpPartySelectionNfcDialogModule;
        this.analyticsHelperProvider = jVar;
    }

    public static MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory create(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, j<k> jVar) {
        return new MmdpPartySelectionNfcDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(mmdpPartySelectionNfcDialogModule, jVar);
    }

    public static MmdpNfcDisabledDialogAnalyticsHelper provideNfcAnalyticsHelper$mmdp_lib_release(MmdpPartySelectionNfcDialogModule mmdpPartySelectionNfcDialogModule, k kVar) {
        return (MmdpNfcDisabledDialogAnalyticsHelper) i.e(mmdpPartySelectionNfcDialogModule.provideNfcAnalyticsHelper$mmdp_lib_release(kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpNfcDisabledDialogAnalyticsHelper m281get() {
        return provideNfcAnalyticsHelper$mmdp_lib_release(this.module, (k) this.analyticsHelperProvider.get());
    }
}
