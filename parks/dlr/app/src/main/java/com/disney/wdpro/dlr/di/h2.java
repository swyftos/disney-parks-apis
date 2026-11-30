package com.disney.wdpro.dlr.di;

import com.google.gson.Gson;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class h2 implements tk0.e<com.disney.wdpro.commons.n> {
    private final tk0.j<lm.f> decryptionHandlerProvider;
    private final tk0.j<Gson> gsonProvider;
    private final a1 module;

    private h2(a1 a1Var, tk0.j<Gson> jVar, tk0.j<lm.f> jVar2) {
        this.module = a1Var;
        this.gsonProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
    }

    public static h2 a(a1 a1Var, tk0.j<Gson> jVar, tk0.j<lm.f> jVar2) {
        return new h2(a1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.commons.n c(a1 a1Var, Gson gson, lm.f fVar) {
        return (com.disney.wdpro.commons.n) tk0.i.e(a1Var.I(gson, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.n get() {
        return c(this.module, (Gson) this.gsonProvider.get(), (lm.f) this.decryptionHandlerProvider.get());
    }
}
