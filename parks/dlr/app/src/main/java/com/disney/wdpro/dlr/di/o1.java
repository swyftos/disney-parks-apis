package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o1 implements tk0.e<lm.f> {
    private final tk0.j<lm.a> aesDecryptionHandlerProvider;
    private final a1 module;

    private o1(a1 a1Var, tk0.j<lm.a> jVar) {
        this.module = a1Var;
        this.aesDecryptionHandlerProvider = jVar;
    }

    public static o1 a(a1 a1Var, tk0.j<lm.a> jVar) {
        return new o1(a1Var, jVar);
    }

    public static lm.f c(a1 a1Var, lm.a aVar) {
        return (lm.f) tk0.i.e(a1Var.p(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public lm.f get() {
        return c(this.module, (lm.a) this.aesDecryptionHandlerProvider.get());
    }
}
