package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class q2 implements jm0.e<com.disney.wdpro.commons.deeplink.c0> {
    private final o2 module;
    private final jm0.j<c2> providerProvider;

    private q2(o2 o2Var, jm0.j<c2> jVar) {
        this.module = o2Var;
        this.providerProvider = jVar;
    }

    public static q2 a(o2 o2Var, jm0.j<c2> jVar) {
        return new q2(o2Var, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.c0 c(o2 o2Var, c2 c2Var) {
        return (com.disney.wdpro.commons.deeplink.c0) jm0.i.e(o2Var.b(c2Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.c0 get() {
        return c(this.module, (c2) this.providerProvider.get());
    }
}
