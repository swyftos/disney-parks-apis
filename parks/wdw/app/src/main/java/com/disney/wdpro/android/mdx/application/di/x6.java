package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.my_plans_ui.ui.activity.ResortHybridEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class x6 implements jm0.e<ResortHybridEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private x6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static x6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new x6(f5Var, jVar);
    }

    public static ResortHybridEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (ResortHybridEnvironment) jm0.i.e(f5Var.S(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ResortHybridEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
