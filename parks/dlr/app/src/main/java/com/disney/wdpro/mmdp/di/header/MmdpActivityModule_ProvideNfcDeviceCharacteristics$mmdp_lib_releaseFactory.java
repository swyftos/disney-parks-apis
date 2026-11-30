package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpActivityModule_ProvideNfcDeviceCharacteristics$mmdp_lib_releaseFactory implements e<MmdpDeviceNfcCharacteristics> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideNfcDeviceCharacteristics$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideNfcDeviceCharacteristics$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideNfcDeviceCharacteristics$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static MmdpDeviceNfcCharacteristics provideNfcDeviceCharacteristics$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (MmdpDeviceNfcCharacteristics) i.e(mmdpActivityModule.provideNfcDeviceCharacteristics$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDeviceNfcCharacteristics m180get() {
        return provideNfcDeviceCharacteristics$mmdp_lib_release(this.module);
    }
}
