package com.disney.wdpro.support.di;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public final class j implements jm0.e<z80.b> {
    private final jm0.j<Context> contextProvider;
    private final i module;
    private final jm0.j<com.disney.wdpro.commons.utils.y> sharedPreferencesProvider;

    private j(i iVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        this.module = iVar;
        this.contextProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static j a(i iVar, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.utils.y> jVar2) {
        return new j(iVar, jVar, jVar2);
    }

    public static z80.b c(i iVar, Context context, com.disney.wdpro.commons.utils.y yVar) {
        return (z80.b) jm0.i.e(iVar.a(context, yVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z80.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.utils.y) this.sharedPreferencesProvider.get());
    }
}
