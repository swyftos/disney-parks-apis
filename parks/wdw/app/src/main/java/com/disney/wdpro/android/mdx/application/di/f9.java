package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class f9 implements jm0.e<com.disney.wdpro.hawkeye.services.environment.a> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final d9 module;

    private f9(d9 d9Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = d9Var;
        this.environmentProvider = jVar;
    }

    public static f9 a(d9 d9Var, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new f9(d9Var, jVar);
    }

    public static com.disney.wdpro.hawkeye.services.environment.a c(d9 d9Var, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (com.disney.wdpro.hawkeye.services.environment.a) jm0.i.e(d9Var.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.services.environment.a get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
