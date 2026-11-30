package com.disney.wdpro.facilityui;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class i implements tk0.e<com.disney.wdpro.commons.deeplink.a0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final d module;

    private i(d dVar, tk0.j<Context> jVar, tk0.j<yn.l> jVar2) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static i a(d dVar, tk0.j<Context> jVar, tk0.j<yn.l> jVar2) {
        return new i(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.commons.deeplink.a0 c(d dVar, Context context, sk0.a<yn.l> aVar) {
        return (com.disney.wdpro.commons.deeplink.a0) tk0.i.e(dVar.f(context, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.a0 get() {
        return c(this.module, (Context) this.contextProvider.get(), tk0.d.c(this.facilityRepositoryProvider));
    }
}
