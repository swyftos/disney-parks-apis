package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory implements e<MmdpNfcDisabledDialogAnalyticsHelper> {
    private final j<qm.j> analyticsHelperProvider;
    private final MmdpManagePassesNfcDisabledDialogModule module;

    private MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<qm.j> jVar) {
        this.module = mmdpManagePassesNfcDisabledDialogModule;
        this.analyticsHelperProvider = jVar;
    }

    public static MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory create(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, j<qm.j> jVar) {
        return new MmdpManagePassesNfcDisabledDialogModule_ProvideNfcAnalyticsHelper$mmdp_lib_releaseFactory(mmdpManagePassesNfcDisabledDialogModule, jVar);
    }

    public static MmdpNfcDisabledDialogAnalyticsHelper provideNfcAnalyticsHelper$mmdp_lib_release(MmdpManagePassesNfcDisabledDialogModule mmdpManagePassesNfcDisabledDialogModule, qm.j jVar) {
        return (MmdpNfcDisabledDialogAnalyticsHelper) i.e(mmdpManagePassesNfcDisabledDialogModule.provideNfcAnalyticsHelper$mmdp_lib_release(jVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpNfcDisabledDialogAnalyticsHelper m245get() {
        return provideNfcAnalyticsHelper$mmdp_lib_release(this.module, (qm.j) this.analyticsHelperProvider.get());
    }
}
