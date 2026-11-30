package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderAssetModule_ProvideAssetTypeRendererFactory$recommender_lib_releaseFactory implements tk0.e<MAAssetTypeRendererFactory> {
    private final tk0.j<MADefaultAssetTypeRendererFactory> defaultRenderersFactoryProvider;
    private final RecommenderAssetModule module;

    private RecommenderAssetModule_ProvideAssetTypeRendererFactory$recommender_lib_releaseFactory(RecommenderAssetModule recommenderAssetModule, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        this.module = recommenderAssetModule;
        this.defaultRenderersFactoryProvider = jVar;
    }

    public static RecommenderAssetModule_ProvideAssetTypeRendererFactory$recommender_lib_releaseFactory create(RecommenderAssetModule recommenderAssetModule, tk0.j<MADefaultAssetTypeRendererFactory> jVar) {
        return new RecommenderAssetModule_ProvideAssetTypeRendererFactory$recommender_lib_releaseFactory(recommenderAssetModule, jVar);
    }

    public static MAAssetTypeRendererFactory provideAssetTypeRendererFactory$recommender_lib_release(RecommenderAssetModule recommenderAssetModule, MADefaultAssetTypeRendererFactory mADefaultAssetTypeRendererFactory) {
        return (MAAssetTypeRendererFactory) tk0.i.e(recommenderAssetModule.provideAssetTypeRendererFactory$recommender_lib_release(mADefaultAssetTypeRendererFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAssetTypeRendererFactory m71get() {
        return provideAssetTypeRendererFactory$recommender_lib_release(this.module, (MADefaultAssetTypeRendererFactory) this.defaultRenderersFactoryProvider.get());
    }
}
