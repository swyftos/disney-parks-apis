package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.ui.interfaces.KaleidoscopeProvider;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderInitializer_Factory implements tk0.e<RecommenderInitializer> {
    private final tk0.j<KaleidoscopeProvider> kaleidoscopeProvider;

    private RecommenderInitializer_Factory(tk0.j<KaleidoscopeProvider> jVar) {
        this.kaleidoscopeProvider = jVar;
    }

    public static RecommenderInitializer_Factory create(tk0.j<KaleidoscopeProvider> jVar) {
        return new RecommenderInitializer_Factory(jVar);
    }

    public static RecommenderInitializer newInstance(KaleidoscopeProvider kaleidoscopeProvider) {
        return new RecommenderInitializer(kaleidoscopeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderInitializer m75get() {
        return newInstance((KaleidoscopeProvider) this.kaleidoscopeProvider.get());
    }
}
