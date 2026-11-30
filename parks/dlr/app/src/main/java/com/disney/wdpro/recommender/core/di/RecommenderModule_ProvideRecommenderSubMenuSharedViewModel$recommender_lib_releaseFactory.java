package com.disney.wdpro.recommender.core.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.recommender.core.viewmodels.RecommenderSubMenuSharedViewModel;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderSubMenuSharedViewModel$recommender_lib_releaseFactory implements tk0.e<r1> {
    private final tk0.j<RecommenderSubMenuSharedViewModel> modelProvider;
    private final RecommenderModule module;

    private RecommenderModule_ProvideRecommenderSubMenuSharedViewModel$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<RecommenderSubMenuSharedViewModel> jVar) {
        this.module = recommenderModule;
        this.modelProvider = jVar;
    }

    public static RecommenderModule_ProvideRecommenderSubMenuSharedViewModel$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<RecommenderSubMenuSharedViewModel> jVar) {
        return new RecommenderModule_ProvideRecommenderSubMenuSharedViewModel$recommender_lib_releaseFactory(recommenderModule, jVar);
    }

    public static r1 provideRecommenderSubMenuSharedViewModel$recommender_lib_release(RecommenderModule recommenderModule, RecommenderSubMenuSharedViewModel recommenderSubMenuSharedViewModel) {
        return (r1) tk0.i.e(recommenderModule.provideRecommenderSubMenuSharedViewModel$recommender_lib_release(recommenderSubMenuSharedViewModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m97get() {
        return provideRecommenderSubMenuSharedViewModel$recommender_lib_release(this.module, (RecommenderSubMenuSharedViewModel) this.modelProvider.get());
    }
}
