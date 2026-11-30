package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class t0 implements jm0.e<AuthConfig> {
    private final jm0.j<Context> contextProvider;
    private final m0 module;

    private t0(m0 m0Var, jm0.j<Context> jVar) {
        this.module = m0Var;
        this.contextProvider = jVar;
    }

    public static t0 a(m0 m0Var, jm0.j<Context> jVar) {
        return new t0(m0Var, jVar);
    }

    public static AuthConfig c(m0 m0Var, Context context) {
        return (AuthConfig) jm0.i.e(m0Var.k(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthConfig get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
