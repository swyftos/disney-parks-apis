package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.recommender.core.RecommenderConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class ea implements jm0.e<RecommenderConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final da module;

    private ea(da daVar, jm0.j<Context> jVar) {
        this.module = daVar;
        this.contextProvider = jVar;
    }

    public static ea a(da daVar, jm0.j<Context> jVar) {
        return new ea(daVar, jVar);
    }

    public static RecommenderConfiguration c(da daVar, Context context) {
        return (RecommenderConfiguration) jm0.i.e(daVar.a(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommenderConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
