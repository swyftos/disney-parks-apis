package com.disney.wdpro.recommender.core.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvidesRecommenderMapDetailsProviderFactory implements tk0.e<RecommenderMapDetailsProvider> {
    private final tk0.j<Context> contextProvider;
    private final RecommenderModule module;

    private RecommenderModule_ProvidesRecommenderMapDetailsProviderFactory(RecommenderModule recommenderModule, tk0.j<Context> jVar) {
        this.module = recommenderModule;
        this.contextProvider = jVar;
    }

    public static RecommenderModule_ProvidesRecommenderMapDetailsProviderFactory create(RecommenderModule recommenderModule, tk0.j<Context> jVar) {
        return new RecommenderModule_ProvidesRecommenderMapDetailsProviderFactory(recommenderModule, jVar);
    }

    public static RecommenderMapDetailsProvider providesRecommenderMapDetailsProvider(RecommenderModule recommenderModule, Context context) {
        return (RecommenderMapDetailsProvider) tk0.i.e(recommenderModule.providesRecommenderMapDetailsProvider(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMapDetailsProvider m105get() {
        return providesRecommenderMapDetailsProvider(this.module, (Context) this.contextProvider.get());
    }
}
