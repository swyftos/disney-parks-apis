package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class u0 implements jm0.e<en.f> {
    private final jm0.j<en.a> aesDecryptionHandlerProvider;
    private final m0 module;

    private u0(m0 m0Var, jm0.j<en.a> jVar) {
        this.module = m0Var;
        this.aesDecryptionHandlerProvider = jVar;
    }

    public static u0 a(m0 m0Var, jm0.j<en.a> jVar) {
        return new u0(m0Var, jVar);
    }

    public static en.f c(m0 m0Var, en.a aVar) {
        return (en.f) jm0.i.e(m0Var.l(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public en.f get() {
        return c(this.module, (en.a) this.aesDecryptionHandlerProvider.get());
    }
}
