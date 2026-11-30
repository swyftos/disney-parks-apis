package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class q1 implements jm0.e<com.disney.wdpro.park.v> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.l> finderNavigationEntriesProvider;
    private final m0 module;

    private q1(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.l> jVar) {
        this.module = m0Var;
        this.finderNavigationEntriesProvider = jVar;
    }

    public static q1 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.application.l> jVar) {
        return new q1(m0Var, jVar);
    }

    public static com.disney.wdpro.park.v c(m0 m0Var, com.disney.wdpro.android.mdx.application.l lVar) {
        return (com.disney.wdpro.park.v) jm0.i.e(m0Var.H(lVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.v get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.l) this.finderNavigationEntriesProvider.get());
    }
}
