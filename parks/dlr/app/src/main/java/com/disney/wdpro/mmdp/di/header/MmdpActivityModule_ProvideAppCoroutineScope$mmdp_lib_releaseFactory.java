package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.ma.support.core.AppCoroutineScope;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpActivityModule_ProvideAppCoroutineScope$mmdp_lib_releaseFactory implements e<AppCoroutineScope> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideAppCoroutineScope$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideAppCoroutineScope$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideAppCoroutineScope$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static AppCoroutineScope provideAppCoroutineScope$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (AppCoroutineScope) i.e(mmdpActivityModule.provideAppCoroutineScope$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AppCoroutineScope m173get() {
        return provideAppCoroutineScope$mmdp_lib_release(this.module);
    }
}
