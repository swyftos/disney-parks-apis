package com.disney.wdpro.mmdp.di.header;

import android.net.ConnectivityManager;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpActivityModule_ProvideConnectivityManagerFactory implements e<ConnectivityManager> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvideConnectivityManagerFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvideConnectivityManagerFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvideConnectivityManagerFactory(mmdpActivityModule);
    }

    public static ConnectivityManager provideConnectivityManager(MmdpActivityModule mmdpActivityModule) {
        return (ConnectivityManager) i.e(mmdpActivityModule.provideConnectivityManager());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConnectivityManager m177get() {
        return provideConnectivityManager(this.module);
    }
}
