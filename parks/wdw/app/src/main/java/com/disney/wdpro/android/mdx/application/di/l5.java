package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class l5 implements jm0.e<CommerceCheckoutEnvironment> {
    private final f5 module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private l5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.wdwEnvironmentProvider = jVar;
    }

    public static l5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new l5(f5Var, jVar);
    }

    public static CommerceCheckoutEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (CommerceCheckoutEnvironment) jm0.i.e(f5Var.g(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
