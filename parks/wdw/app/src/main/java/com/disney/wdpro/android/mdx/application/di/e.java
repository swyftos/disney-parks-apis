package com.disney.wdpro.android.mdx.application.di;

import android.app.Application;

/* JADX INFO: loaded from: classes32.dex */
public final class e implements jm0.e<az.a> {
    private final jm0.j<Application> applicationProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final d module;

    private e(d dVar, jm0.j<Application> jVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar2) {
        this.module = dVar;
        this.applicationProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static e a(d dVar, jm0.j<Application> jVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar2) {
        return new e(dVar, jVar, jVar2);
    }

    public static az.a c(d dVar, Application application, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (az.a) jm0.i.e(dVar.a(application, eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public az.a get() {
        return c(this.module, (Application) this.applicationProvider.get(), (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
