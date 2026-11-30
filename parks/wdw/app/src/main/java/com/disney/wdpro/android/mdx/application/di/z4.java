package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes32.dex */
public final class z4 implements jm0.e<XIdProvider> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final x4 module;

    private z4(x4 x4Var, jm0.j<AuthenticationManager> jVar) {
        this.module = x4Var;
        this.authenticationManagerProvider = jVar;
    }

    public static z4 a(x4 x4Var, jm0.j<AuthenticationManager> jVar) {
        return new z4(x4Var, jVar);
    }

    public static XIdProvider c(x4 x4Var, AuthenticationManager authenticationManager) {
        return (XIdProvider) jm0.i.e(x4Var.c(authenticationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public XIdProvider get() {
        return c(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
