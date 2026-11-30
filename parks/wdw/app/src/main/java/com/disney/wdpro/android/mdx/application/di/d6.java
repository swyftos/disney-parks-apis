package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.payments.models.PaymentsEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class d6 implements jm0.e<PaymentsEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final f5 module;

    private d6(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.environmentProvider = jVar;
    }

    public static d6 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new d6(f5Var, jVar);
    }

    public static PaymentsEnvironment c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (PaymentsEnvironment) jm0.i.e(f5Var.y(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PaymentsEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
