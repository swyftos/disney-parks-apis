package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class g implements jm0.e<com.disney.wdpro.park.braze.c> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.park.braze.b> environmentProvider;
    private final d module;

    private g(d dVar, jm0.j<com.disney.wdpro.park.braze.b> jVar, jm0.j<Context> jVar2) {
        this.module = dVar;
        this.environmentProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static g a(d dVar, jm0.j<com.disney.wdpro.park.braze.b> jVar, jm0.j<Context> jVar2) {
        return new g(dVar, jVar, jVar2);
    }

    public static com.disney.wdpro.park.braze.c c(d dVar, com.disney.wdpro.park.braze.b bVar, Context context) {
        return (com.disney.wdpro.park.braze.c) jm0.i.e(dVar.c(bVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.braze.c get() {
        return c(this.module, (com.disney.wdpro.park.braze.b) this.environmentProvider.get(), (Context) this.contextProvider.get());
    }
}
