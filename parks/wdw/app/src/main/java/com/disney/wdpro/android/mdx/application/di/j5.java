package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class j5 implements jm0.e<com.disney.wdpro.park.braze.b> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final f5 module;

    private j5(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = f5Var;
        this.environmentProvider = jVar;
    }

    public static j5 a(f5 f5Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new j5(f5Var, jVar);
    }

    public static com.disney.wdpro.park.braze.b c(f5 f5Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (com.disney.wdpro.park.braze.b) jm0.i.e(f5Var.e(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.braze.b get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
