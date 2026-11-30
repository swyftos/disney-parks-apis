package com.disney.wdpro.hawkeye.ui.di;

import android.content.Context;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements jm0.e<com.disney.wdpro.hawkeye.headless.api.c> {
    private final jm0.j<Context> contextProvider;
    private final a module;
    private final jm0.j<ev.b> reporterProvider;

    private b(a aVar, jm0.j<ev.b> jVar, jm0.j<Context> jVar2) {
        this.module = aVar;
        this.reporterProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static b a(a aVar, jm0.j<ev.b> jVar, jm0.j<Context> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.headless.api.c c(a aVar, ev.b bVar, Context context) {
        return (com.disney.wdpro.hawkeye.headless.api.c) jm0.i.e(aVar.a(bVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.headless.api.c get() {
        return c(this.module, (ev.b) this.reporterProvider.get(), (Context) this.contextProvider.get());
    }
}
