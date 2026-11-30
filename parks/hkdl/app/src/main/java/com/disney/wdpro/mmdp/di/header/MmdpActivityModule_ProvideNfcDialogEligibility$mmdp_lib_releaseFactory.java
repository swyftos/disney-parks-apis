package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpActivityModule_ProvideNfcDialogEligibility$mmdp_lib_releaseFactory implements e<MmdpNfcDisabledAlertEligibilityRepository> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideNfcDialogEligibility$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideNfcDialogEligibility$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideNfcDialogEligibility$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static MmdpNfcDisabledAlertEligibilityRepository provideNfcDialogEligibility$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (MmdpNfcDisabledAlertEligibilityRepository) i.e(mmdpActivityModule.provideNfcDialogEligibility$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpNfcDisabledAlertEligibilityRepository m181get() {
        return provideNfcDialogEligibility$mmdp_lib_release(this.module);
    }
}
