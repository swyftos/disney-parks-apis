package com.disney.wdpro.async_messaging.auth;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements jm0.e<b> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private c(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static c a(j<AuthenticationManager> jVar) {
        return new c(jVar);
    }

    public static b c(AuthenticationManager authenticationManager) {
        return new b(authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
