package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.recommender.core.RecommenderConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class w3 implements tk0.e<RecommenderConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final v3 module;

    private w3(v3 v3Var, tk0.j<Context> jVar) {
        this.module = v3Var;
        this.contextProvider = jVar;
    }

    public static w3 a(v3 v3Var, tk0.j<Context> jVar) {
        return new w3(v3Var, jVar);
    }

    public static RecommenderConfiguration c(v3 v3Var, Context context) {
        return (RecommenderConfiguration) tk0.i.e(v3Var.a(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecommenderConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
