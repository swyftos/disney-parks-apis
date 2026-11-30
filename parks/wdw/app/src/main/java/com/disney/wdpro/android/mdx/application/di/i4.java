package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class i4 implements jm0.e<wo.b> {
    private final jm0.j<com.disney.wdpro.park.cta.c> dynamicCTAProvider;
    private final k3 module;

    private i4(k3 k3Var, jm0.j<com.disney.wdpro.park.cta.c> jVar) {
        this.module = k3Var;
        this.dynamicCTAProvider = jVar;
    }

    public static i4 a(k3 k3Var, jm0.j<com.disney.wdpro.park.cta.c> jVar) {
        return new i4(k3Var, jVar);
    }

    public static wo.b c(k3 k3Var, com.disney.wdpro.park.cta.c cVar) {
        return (wo.b) jm0.i.e(k3Var.B(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wo.b get() {
        return c(this.module, (com.disney.wdpro.park.cta.c) this.dynamicCTAProvider.get());
    }
}
