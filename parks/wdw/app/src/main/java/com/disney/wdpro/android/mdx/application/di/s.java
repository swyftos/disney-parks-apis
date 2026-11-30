package com.disney.wdpro.android.mdx.application.di;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes32.dex */
public final class s implements jm0.e<com.disney.wdpro.commons.n> {
    private final jm0.j<en.f> decryptionHandlerProvider;
    private final jm0.j<Gson> gsonProvider;
    private final d module;

    private s(d dVar, jm0.j<Gson> jVar, jm0.j<en.f> jVar2) {
        this.module = dVar;
        this.gsonProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
    }

    public static s a(d dVar, jm0.j<Gson> jVar, jm0.j<en.f> jVar2) {
        return new s(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.commons.n c(d dVar, Gson gson, en.f fVar) {
        return (com.disney.wdpro.commons.n) jm0.i.e(dVar.o(gson, fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.n get() {
        return c(this.module, (Gson) this.gsonProvider.get(), (en.f) this.decryptionHandlerProvider.get());
    }
}
