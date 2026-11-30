package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;

/* JADX INFO: loaded from: classes32.dex */
public final class ga implements jm0.e<RecommenderSecretConfig> {
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final da module;

    private ga(da daVar, jm0.j<c5> jVar) {
        this.module = daVar;
        this.mdxSecretConfigProvider = jVar;
    }

    public static ga a(da daVar, jm0.j<c5> jVar) {
        return new ga(daVar, jVar);
    }

    public static RecommenderSecretConfig c(da daVar, c5 c5Var) {
        return (RecommenderSecretConfig) jm0.i.e(daVar.c(c5Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommenderSecretConfig get() {
        return c(this.module, (c5) this.mdxSecretConfigProvider.get());
    }
}
