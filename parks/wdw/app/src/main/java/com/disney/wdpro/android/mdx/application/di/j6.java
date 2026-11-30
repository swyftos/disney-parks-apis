package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.key.business.ResortKeyEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class j6 implements jm0.e<ResortKeyEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private j6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static j6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new j6(f5Var, jVar);
    }

    public static ResortKeyEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (ResortKeyEnvironment) jm0.i.e(f5Var.E(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortKeyEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
