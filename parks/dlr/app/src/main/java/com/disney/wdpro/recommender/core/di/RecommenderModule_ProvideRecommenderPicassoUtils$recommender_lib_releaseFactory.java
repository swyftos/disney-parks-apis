package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderPicassoUtils$recommender_lib_releaseFactory implements tk0.e<PicassoUtils> {
    private final tk0.j<Context> contextProvider;
    private final RecommenderModule module;

    private RecommenderModule_ProvideRecommenderPicassoUtils$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<Context> jVar) {
        this.module = recommenderModule;
        this.contextProvider = jVar;
    }

    public static RecommenderModule_ProvideRecommenderPicassoUtils$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<Context> jVar) {
        return new RecommenderModule_ProvideRecommenderPicassoUtils$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static PicassoUtils provideRecommenderPicassoUtils$recommender_lib_release(RecommenderModule recommenderModule, Context context) {
        return (PicassoUtils) tk0.i.e(recommenderModule.provideRecommenderPicassoUtils$recommender_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PicassoUtils m94get() {
        return provideRecommenderPicassoUtils$recommender_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
