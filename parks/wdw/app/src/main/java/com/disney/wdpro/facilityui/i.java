package com.disney.wdpro.facilityui;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<com.disney.wdpro.commons.deeplink.c0> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final d module;

    private i(d dVar, jm0.j<Context> jVar, jm0.j<oo.m> jVar2) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static i a(d dVar, jm0.j<Context> jVar, jm0.j<oo.m> jVar2) {
        return new i(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.commons.deeplink.c0 c(d dVar, Context context, im0.a<oo.m> aVar) {
        return (com.disney.wdpro.commons.deeplink.c0) jm0.i.e(dVar.f(context, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.c0 get() {
        return c(this.module, (Context) this.contextProvider.get(), jm0.d.c(this.facilityRepositoryProvider));
    }
}
