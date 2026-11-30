package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class h5 implements jm0.e<AuthEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private h5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static h5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new h5(f5Var, jVar);
    }

    public static AuthEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (AuthEnvironment) jm0.i.e(f5Var.c(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
