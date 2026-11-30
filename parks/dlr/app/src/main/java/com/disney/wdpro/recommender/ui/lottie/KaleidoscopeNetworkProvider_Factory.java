package com.disney.wdpro.recommender.ui.lottie;

import com.disney.wdpro.httpclient.l;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class KaleidoscopeNetworkProvider_Factory implements tk0.e<KaleidoscopeNetworkProvider> {
    private final j<l> apiClientProvider;

    private KaleidoscopeNetworkProvider_Factory(j<l> jVar) {
        this.apiClientProvider = jVar;
    }

    public static KaleidoscopeNetworkProvider_Factory create(j<l> jVar) {
        return new KaleidoscopeNetworkProvider_Factory(jVar);
    }

    public static KaleidoscopeNetworkProvider newInstance(l lVar) {
        return new KaleidoscopeNetworkProvider(lVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KaleidoscopeNetworkProvider m84get() {
        return newInstance((l) this.apiClientProvider.get());
    }
}
