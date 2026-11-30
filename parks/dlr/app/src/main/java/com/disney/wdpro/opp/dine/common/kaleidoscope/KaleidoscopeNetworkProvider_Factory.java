package com.disney.wdpro.opp.dine.common.kaleidoscope;

import com.disney.wdpro.httpclient.y;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class KaleidoscopeNetworkProvider_Factory implements tk0.e<KaleidoscopeNetworkProvider> {
    private final j<y> oAuthApiClientProvider;

    private KaleidoscopeNetworkProvider_Factory(j<y> jVar) {
        this.oAuthApiClientProvider = jVar;
    }

    public static KaleidoscopeNetworkProvider_Factory create(j<y> jVar) {
        return new KaleidoscopeNetworkProvider_Factory(jVar);
    }

    public static KaleidoscopeNetworkProvider newInstance(y yVar) {
        return new KaleidoscopeNetworkProvider(yVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KaleidoscopeNetworkProvider m1002get() {
        return newInstance((y) this.oAuthApiClientProvider.get());
    }
}
