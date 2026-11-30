package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes35.dex */
public final class g0 implements jm0.e<f0> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<a> dashSecureApiClientProvider;

    private g0(jm0.j<a> jVar, jm0.j<AuthenticationManager> jVar2) {
        this.dashSecureApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static g0 a(jm0.j<a> jVar, jm0.j<AuthenticationManager> jVar2) {
        return new g0(jVar, jVar2);
    }

    public static f0 c(a aVar, AuthenticationManager authenticationManager) {
        return new f0(aVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f0 get() {
        return c((a) this.dashSecureApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
