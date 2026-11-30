package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.aligator.c;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpActivityModule_ProvideNavigator$mmdp_lib_releaseFactory implements e<c> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideNavigator$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideNavigator$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideNavigator$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static c provideNavigator$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (c) i.e(mmdpActivityModule.getNavigator());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c m179get() {
        return provideNavigator$mmdp_lib_release(this.module);
    }
}
