package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.services.environment.OrionEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class rc implements jm0.e<OrionEnvironment> {
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> environmentProvider;
    private final nc module;

    private rc(nc ncVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = ncVar;
        this.environmentProvider = jVar;
    }

    public static rc a(nc ncVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new rc(ncVar, jVar);
    }

    public static OrionEnvironment c(nc ncVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (OrionEnvironment) jm0.i.e(ncVar.f(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.environmentProvider.get());
    }
}
