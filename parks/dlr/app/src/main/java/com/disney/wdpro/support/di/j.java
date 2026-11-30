package com.disney.wdpro.support.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class j implements tk0.e<z70.b> {
    private final tk0.j<Context> contextProvider;
    private final i module;
    private final tk0.j<com.disney.wdpro.commons.utils.y> sharedPreferencesProvider;

    private j(i iVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        this.module = iVar;
        this.contextProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static j a(i iVar, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        return new j(iVar, jVar, jVar2);
    }

    public static z70.b c(i iVar, Context context, com.disney.wdpro.commons.utils.y yVar) {
        return (z70.b) tk0.i.e(iVar.a(context, yVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z70.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.y) this.sharedPreferencesProvider.get());
    }
}
