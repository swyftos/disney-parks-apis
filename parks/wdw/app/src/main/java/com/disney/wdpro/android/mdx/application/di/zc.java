package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class zc implements jm0.e<z60.a> {
    private final xc module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private zc(xc xcVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = xcVar;
        this.wdwEnvironmentProvider = jVar;
    }

    public static zc a(xc xcVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new zc(xcVar, jVar);
    }

    public static z60.a c(xc xcVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (z60.a) jm0.i.e(xcVar.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z60.a get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
