package com.disney.wdpro.hawkeye.ui.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class b implements tk0.e<com.disney.wdpro.hawkeye.headless.api.c> {
    private final tk0.j<Context> contextProvider;
    private final a module;
    private final tk0.j<ru.b> reporterProvider;

    private b(a aVar, tk0.j<ru.b> jVar, tk0.j<Context> jVar2) {
        this.module = aVar;
        this.reporterProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static b a(a aVar, tk0.j<ru.b> jVar, tk0.j<Context> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.headless.api.c c(a aVar, ru.b bVar, Context context) {
        return (com.disney.wdpro.hawkeye.headless.api.c) tk0.i.e(aVar.a(bVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.headless.api.c get() {
        return c(this.module, (ru.b) this.reporterProvider.get(), (Context) this.contextProvider.get());
    }
}
