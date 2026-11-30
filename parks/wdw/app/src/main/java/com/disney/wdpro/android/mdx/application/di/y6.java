package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class y6 implements jm0.e<RemoteConfigEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private y6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static y6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new y6(f5Var, jVar);
    }

    public static RemoteConfigEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (RemoteConfigEnvironment) jm0.i.e(f5Var.T(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
