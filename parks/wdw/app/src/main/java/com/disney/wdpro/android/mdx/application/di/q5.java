package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class q5 implements jm0.e<DTREnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private q5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static q5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new q5(f5Var, jVar);
    }

    public static DTREnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (DTREnvironment) jm0.i.e(f5Var.l(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DTREnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
