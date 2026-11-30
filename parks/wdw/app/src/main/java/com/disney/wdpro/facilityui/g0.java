package com.disney.wdpro.facilityui;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements jm0.e<hn.a> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> localeProvider;
    private final d module;

    private g0(d dVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.i18n.a> jVar2) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.localeProvider = jVar2;
    }

    public static g0 a(d dVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.i18n.a> jVar2) {
        return new g0(dVar, jVar, jVar2);
    }

    public static hn.a c(d dVar, Context context, com.disney.wdpro.commons.i18n.a aVar) {
        return (hn.a) jm0.i.e(dVar.D(context, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hn.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.i18n.a) this.localeProvider.get());
    }
}
