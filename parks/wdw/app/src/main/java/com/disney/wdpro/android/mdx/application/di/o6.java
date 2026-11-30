package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.secommerce.service.model.SpecialEventsEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class o6 implements jm0.e<SpecialEventsEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private o6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static o6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new o6(f5Var, jVar);
    }

    public static SpecialEventsEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (SpecialEventsEnvironment) jm0.i.e(f5Var.J(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpecialEventsEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
