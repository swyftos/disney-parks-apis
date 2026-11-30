package com.disney.wdpro.facilityui;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g0 implements tk0.e<pm.a> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> localeProvider;
    private final d module;

    private g0(d dVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.i18n.a> jVar2) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.localeProvider = jVar2;
    }

    public static g0 a(d dVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.i18n.a> jVar2) {
        return new g0(dVar, jVar, jVar2);
    }

    public static pm.a c(d dVar, Context context, com.disney.wdpro.commons.i18n.a aVar) {
        return (pm.a) tk0.i.e(dVar.D(context, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public pm.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.i18n.a) this.localeProvider.get());
    }
}
