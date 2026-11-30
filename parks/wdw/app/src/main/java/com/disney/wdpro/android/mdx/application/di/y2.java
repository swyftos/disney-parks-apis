package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class y2 implements jm0.e<DineCheckInServiceEnvironment> {
    private final w2 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private y2(w2 w2Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = w2Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static y2 a(w2 w2Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new y2(w2Var, jVar);
    }

    public static DineCheckInServiceEnvironment c(w2 w2Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (DineCheckInServiceEnvironment) jm0.i.e(w2Var.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineCheckInServiceEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
