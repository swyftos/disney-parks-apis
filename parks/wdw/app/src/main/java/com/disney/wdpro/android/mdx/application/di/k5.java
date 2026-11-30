package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.commons.business.CheckoutEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class k5 implements jm0.e<CheckoutEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private k5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static k5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new k5(f5Var, jVar);
    }

    public static CheckoutEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (CheckoutEnvironment) jm0.i.e(f5Var.f(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CheckoutEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
