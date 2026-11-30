package com.disney.wdpro.mmdp.di.assets;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAssetsModule_ProvideDefaultPeptasiaIconColor$mmdp_lib_releaseFactory implements e<Integer> {
    private final MmdpAssetsModule module;

    private MmdpAssetsModule_ProvideDefaultPeptasiaIconColor$mmdp_lib_releaseFactory(MmdpAssetsModule mmdpAssetsModule) {
        this.module = mmdpAssetsModule;
    }

    public static MmdpAssetsModule_ProvideDefaultPeptasiaIconColor$mmdp_lib_releaseFactory create(MmdpAssetsModule mmdpAssetsModule) {
        return new MmdpAssetsModule_ProvideDefaultPeptasiaIconColor$mmdp_lib_releaseFactory(mmdpAssetsModule);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m169get() {
        return Integer.valueOf(this.module.provideDefaultPeptasiaIconColor$mmdp_lib_release());
    }
}
