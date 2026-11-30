package com.disney.wdpro.opp.dine.common.kaleidoscope;

import com.disney.wdpro.httpclient.x;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class KaleidoscopeNetworkProvider_Factory implements jm0.e<KaleidoscopeNetworkProvider> {
    private final j<x> oAuthApiClientProvider;

    private KaleidoscopeNetworkProvider_Factory(j<x> jVar) {
        this.oAuthApiClientProvider = jVar;
    }

    public static KaleidoscopeNetworkProvider_Factory create(j<x> jVar) {
        return new KaleidoscopeNetworkProvider_Factory(jVar);
    }

    public static KaleidoscopeNetworkProvider newInstance(x xVar) {
        return new KaleidoscopeNetworkProvider(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KaleidoscopeNetworkProvider m1002get() {
        return newInstance((x) this.oAuthApiClientProvider.get());
    }
}
