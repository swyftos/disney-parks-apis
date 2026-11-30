package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class k2 implements jm0.e<com.disney.wdpro.park.dashboard.module.onboarding.g> {
    private final g2 module;
    private final jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.a> myPlansIDCManagerProvider;

    private k2(g2 g2Var, jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.a> jVar) {
        this.module = g2Var;
        this.myPlansIDCManagerProvider = jVar;
    }

    public static k2 a(g2 g2Var, jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.a> jVar) {
        return new k2(g2Var, jVar);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.g c(g2 g2Var, com.disney.wdpro.android.mdx.dashboard.commands.a aVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.g) jm0.i.e(g2Var.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.g get() {
        return c(this.module, (com.disney.wdpro.android.mdx.dashboard.commands.a) this.myPlansIDCManagerProvider.get());
    }
}
