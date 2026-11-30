package com.disney.wdpro.dash.util;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes35.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;

    private e(jm0.j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static e a(jm0.j<AuthenticationManager> jVar) {
        return new e(jVar);
    }

    public static d c(AuthenticationManager authenticationManager) {
        return new d(authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
