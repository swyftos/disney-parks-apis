package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory implements e<MmdpNfcDisabledDialogAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final MmdpManagePassesNfcDisabledDialogModule module;

    private MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<k> jVar) {
        this.module = mmdpManagePassesNfcDisabledDialogModule;
        this.analyticsHelperProvider = jVar;
    }

    public static MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory create(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<k> jVar) {
        return new MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(mmdpManagePassesNfcDisabledDialogModule, jVar);
    }

    public static MmdpNfcDisabledDialogAnalyticsHelper provideNfcAnalyticsHelper$mmdp_lib_release(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, k kVar) {
        return (MmdpNfcDisabledDialogAnalyticsHelper) i.e(mmdpManagePassesNfcDisabledDialogModule.provideNfcAnalyticsHelper$mmdp_lib_release(kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpNfcDisabledDialogAnalyticsHelper m245get() {
        return provideNfcAnalyticsHelper$mmdp_lib_release(this.module, (k) this.analyticsHelperProvider.get());
    }
}
