package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d0 implements dl0.e<c0> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<a> dashSecureApiClientProvider;

    private d0(dl0.j<a> jVar, dl0.j<AuthenticationManager> jVar2) {
        this.dashSecureApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static d0 a(dl0.j<a> jVar, dl0.j<AuthenticationManager> jVar2) {
        return new d0(jVar, jVar2);
    }

    public static c0 c(a aVar, AuthenticationManager authenticationManager) {
        return new c0(aVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c((a) this.dashSecureApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
