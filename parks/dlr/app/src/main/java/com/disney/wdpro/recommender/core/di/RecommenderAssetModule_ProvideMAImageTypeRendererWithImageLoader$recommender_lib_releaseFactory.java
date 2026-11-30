package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderAssetModule_ProvideMAImageTypeRendererWithImageLoader$recommender_lib_releaseFactory implements tk0.e<MAImageLoader> {
    private final tk0.j<MADefaultImageLoader> defaultLoaderProvider;
    private final RecommenderAssetModule module;

    private RecommenderAssetModule_ProvideMAImageTypeRendererWithImageLoader$recommender_lib_releaseFactory(RecommenderAssetModule recommenderAssetModule, tk0.j<MADefaultImageLoader> jVar) {
        this.module = recommenderAssetModule;
        this.defaultLoaderProvider = jVar;
    }

    public static RecommenderAssetModule_ProvideMAImageTypeRendererWithImageLoader$recommender_lib_releaseFactory create(RecommenderAssetModule recommenderAssetModule, tk0.j<MADefaultImageLoader> jVar) {
        return new RecommenderAssetModule_ProvideMAImageTypeRendererWithImageLoader$recommender_lib_releaseFactory(recommenderAssetModule, jVar);
    }

    public static MAImageLoader provideMAImageTypeRendererWithImageLoader$recommender_lib_release(RecommenderAssetModule recommenderAssetModule, MADefaultImageLoader mADefaultImageLoader) {
        return (MAImageLoader) tk0.i.e(recommenderAssetModule.provideMAImageTypeRendererWithImageLoader$recommender_lib_release(mADefaultImageLoader));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAImageLoader m73get() {
        return provideMAImageTypeRendererWithImageLoader$recommender_lib_release(this.module, (MADefaultImageLoader) this.defaultLoaderProvider.get());
    }
}
