package com.disney.wdpro.recommender.core.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderAssetModule_ProvideDefaultPeptasiaIconColorFactory implements tk0.e<Integer> {
    private final tk0.j<Context> contextProvider;
    private final RecommenderAssetModule module;

    private RecommenderAssetModule_ProvideDefaultPeptasiaIconColorFactory(RecommenderAssetModule recommenderAssetModule, tk0.j<Context> jVar) {
        this.module = recommenderAssetModule;
        this.contextProvider = jVar;
    }

    public static RecommenderAssetModule_ProvideDefaultPeptasiaIconColorFactory create(RecommenderAssetModule recommenderAssetModule, tk0.j<Context> jVar) {
        return new RecommenderAssetModule_ProvideDefaultPeptasiaIconColorFactory(recommenderAssetModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(RecommenderAssetModule recommenderAssetModule, Context context) {
        return recommenderAssetModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m72get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
