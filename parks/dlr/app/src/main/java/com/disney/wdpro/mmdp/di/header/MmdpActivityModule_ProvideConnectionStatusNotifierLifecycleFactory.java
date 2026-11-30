package com.disney.wdpro.mmdp.di.header;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpActivityModule_ProvideConnectionStatusNotifierLifecycleFactory implements e<u> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideConnectionStatusNotifierLifecycleFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideConnectionStatusNotifierLifecycleFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideConnectionStatusNotifierLifecycleFactory(mmdpActivityModule);
    }

    public static u provideConnectionStatusNotifierLifecycle(MmdpActivityModule mmdpActivityModule) {
        return (u) i.e(mmdpActivityModule.provideConnectionStatusNotifierLifecycle());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m176get() {
        return provideConnectionStatusNotifierLifecycle(this.module);
    }
}
