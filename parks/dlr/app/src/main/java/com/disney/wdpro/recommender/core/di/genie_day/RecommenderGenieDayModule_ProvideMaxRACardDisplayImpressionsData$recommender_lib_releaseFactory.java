package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderMaxRACardDisplayImpressionsConfig;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayModule_ProvideMaxRACardDisplayImpressionsData$recommender_lib_releaseFactory implements e<RecommenderMaxRACardDisplayImpressionsConfig> {
    private final RecommenderGenieDayModule module;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private RecommenderGenieDayModule_ProvideMaxRACardDisplayImpressionsData$recommender_lib_releaseFactory(RecommenderGenieDayModule recommenderGenieDayModule, j<RecommenderThemer> jVar) {
        this.module = recommenderGenieDayModule;
        this.recommenderThemerProvider = jVar;
    }

    public static RecommenderGenieDayModule_ProvideMaxRACardDisplayImpressionsData$recommender_lib_releaseFactory create(RecommenderGenieDayModule recommenderGenieDayModule, j<RecommenderThemer> jVar) {
        return new RecommenderGenieDayModule_ProvideMaxRACardDisplayImpressionsData$recommender_lib_releaseFactory(recommenderGenieDayModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMaxRACardDisplayImpressionsConfig m119get() {
        return this.module.provideMaxRACardDisplayImpressionsData$recommender_lib_release((RecommenderThemer) this.recommenderThemerProvider.get());
    }
}
