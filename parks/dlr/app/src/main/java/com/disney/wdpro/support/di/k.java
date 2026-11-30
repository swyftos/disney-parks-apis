package com.disney.wdpro.support.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class k implements tk0.e<a80.b> {
    private final tk0.j<Context> contextProvider;
    private final i module;
    private final tk0.j<com.disney.wdpro.commons.utils.y> sharedPreferencesProvider;

    private k(i iVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        this.module = iVar;
        this.contextProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static k a(i iVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        return new k(iVar, jVar, jVar2);
    }

    public static a80.b c(i iVar, Context context, com.disney.wdpro.commons.utils.y yVar) {
        return (a80.b) tk0.i.e(iVar.b(context, yVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a80.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.y) this.sharedPreferencesProvider.get());
    }
}
