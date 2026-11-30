package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.recommender.services.RecommenderEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class fa implements jm0.e<RecommenderEnvironment> {
    private final da module;
    private final jm0.j<com.disney.wdpro.android.mdx.application.settings.e> wdwEnvironmentProvider;

    private fa(da daVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        this.module = daVar;
        this.wdwEnvironmentProvider = jVar;
    }

    public static fa a(da daVar, jm0.j<com.disney.wdpro.android.mdx.application.settings.e> jVar) {
        return new fa(daVar, jVar);
    }

    public static RecommenderEnvironment c(da daVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return (RecommenderEnvironment) jm0.i.e(daVar.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommenderEnvironment get() {
        return c(this.module, (com.disney.wdpro.android.mdx.application.settings.e) this.wdwEnvironmentProvider.get());
    }
}
