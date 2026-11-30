package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import com.disney.wdpro.recommender.cms.database.RecommenderRepository;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderModule_ProvideRecommenderThemer$recommender_lib_releaseFactory implements tk0.e<RecommenderThemer> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DestinationCode> destinationCodeProvider;
    private final RecommenderModule module;
    private final tk0.j<PicassoUtils> picassoUtilsProvider;
    private final tk0.j<RecommenderRepository> recommenderRepositoryProvider;

    private RecommenderModule_ProvideRecommenderThemer$recommender_lib_releaseFactory(RecommenderModule recommenderModule, tk0.j<Context> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<RecommenderRepository> jVar3, tk0.j<DestinationCode> jVar4) {
        this.module = recommenderModule;
        this.contextProvider = jVar;
        this.picassoUtilsProvider = jVar2;
        this.recommenderRepositoryProvider = jVar3;
        this.destinationCodeProvider = jVar4;
    }

    public static RecommenderModule_ProvideRecommenderThemer$recommender_lib_releaseFactory create(RecommenderModule recommenderModule, tk0.j<Context> jVar, tk0.j<PicassoUtils> jVar2, tk0.j<RecommenderRepository> jVar3, tk0.j<DestinationCode> jVar4) {
        return new RecommenderModule_ProvideRecommenderThemer$recommender_lib_releaseFactory(recommenderModule, jVar, jVar2, jVar3, jVar4);
    }

    public static RecommenderThemer provideRecommenderThemer$recommender_lib_release(RecommenderModule recommenderModule, Context context, PicassoUtils picassoUtils, RecommenderRepository recommenderRepository, DestinationCode destinationCode) {
        return (RecommenderThemer) tk0.i.e(recommenderModule.provideRecommenderThemer$recommender_lib_release(context, picassoUtils, recommenderRepository, destinationCode));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderThemer m98get() {
        return provideRecommenderThemer$recommender_lib_release(this.module, (Context) this.contextProvider.get(), (PicassoUtils) this.picassoUtilsProvider.get(), (RecommenderRepository) this.recommenderRepositoryProvider.get(), (DestinationCode) this.destinationCodeProvider.get());
    }
}
