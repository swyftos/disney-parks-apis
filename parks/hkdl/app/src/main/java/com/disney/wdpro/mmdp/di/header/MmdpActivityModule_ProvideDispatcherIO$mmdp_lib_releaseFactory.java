package com.disney.wdpro.mmdp.di.header;

import dl0.e;
import dl0.i;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpActivityModule_ProvideDispatcherIO$mmdp_lib_releaseFactory implements e<l0> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideDispatcherIO$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideDispatcherIO$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideDispatcherIO$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static l0 provideDispatcherIO$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (l0) i.e(mmdpActivityModule.provideDispatcherIO$mmdp_lib_release());
    }

    public l0 get() {
        return provideDispatcherIO$mmdp_lib_release(this.module);
    }
}
