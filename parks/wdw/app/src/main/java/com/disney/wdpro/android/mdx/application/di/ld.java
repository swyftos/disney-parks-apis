package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class ld implements jm0.e<rk.b> {
    private final jm0.j<c5> configProvider;
    private final kd module;

    private ld(kd kdVar, jm0.j<c5> jVar) {
        this.module = kdVar;
        this.configProvider = jVar;
    }

    public static ld a(kd kdVar, jm0.j<c5> jVar) {
        return new ld(kdVar, jVar);
    }

    public static rk.b c(kd kdVar, c5 c5Var) {
        return (rk.b) jm0.i.e(kdVar.a(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public rk.b get() {
        return c(this.module, (c5) this.configProvider.get());
    }
}
