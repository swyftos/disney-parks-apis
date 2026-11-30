package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class u5 implements jm0.e<com.disney.wdpro.park.hubcampaign.c0> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final f5 module;

    private u5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.environmentProvider = jVar;
    }

    public static u5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new u5(f5Var, jVar);
    }

    public static com.disney.wdpro.park.hubcampaign.c0 c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (com.disney.wdpro.park.hubcampaign.c0) jm0.i.e(f5Var.p(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.hubcampaign.c0 get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
