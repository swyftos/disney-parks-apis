package com.disney.wdpro.park.onetrust;

import com.disney.wdpro.httpclient.y;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class n implements tk0.e<m> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<y> httpApiClientProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<c> oneTrustEnvironmentProvider;

    private n(tk0.j<y> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<c> jVar3, tk0.j<l0> jVar4) {
        this.httpApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.oneTrustEnvironmentProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
    }

    public static n a(tk0.j<y> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<c> jVar3, tk0.j<l0> jVar4) {
        return new n(jVar, jVar2, jVar3, jVar4);
    }

    public static m c(y yVar, com.disney.wdpro.httpclient.authentication.f fVar, c cVar, l0 l0Var) {
        return new m(yVar, fVar, cVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((y) this.httpApiClientProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (c) this.oneTrustEnvironmentProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
