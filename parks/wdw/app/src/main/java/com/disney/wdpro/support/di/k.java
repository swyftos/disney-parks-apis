package com.disney.wdpro.support.di;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public final class k implements jm0.e<a90.b> {
    private final jm0.j<Context> contextProvider;
    private final i module;
    private final jm0.j<com.disney.wdpro.commons.utils.y> sharedPreferencesProvider;

    private k(i iVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        this.module = iVar;
        this.contextProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static k a(i iVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        return new k(iVar, jVar, jVar2);
    }

    public static a90.b c(i iVar, Context context, com.disney.wdpro.commons.utils.y yVar) {
        return (a90.b) jm0.i.e(iVar.b(context, yVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a90.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.y) this.sharedPreferencesProvider.get());
    }
}
