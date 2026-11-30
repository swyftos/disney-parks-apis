package com.disney.wdpro.park.onetrust;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class n implements jm0.e<m> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<x> httpApiClientProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<c> oneTrustEnvironmentProvider;

    private n(jm0.j<x> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<c> jVar3, jm0.j<l0> jVar4) {
        this.httpApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.oneTrustEnvironmentProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
    }

    public static n a(jm0.j<x> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<c> jVar3, jm0.j<l0> jVar4) {
        return new n(jVar, jVar2, jVar3, jVar4);
    }

    public static m c(x xVar, AuthenticationManager authenticationManager, c cVar, l0 l0Var) {
        return new m(xVar, authenticationManager, cVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((x) this.httpApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (c) this.oneTrustEnvironmentProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
