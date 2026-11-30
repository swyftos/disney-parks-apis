package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayModule_ProvideCacheTTLInSeconds$recommender_lib_releaseFactory implements e<Integer> {
    private final RecommenderGenieDayModule module;
    private final j<RecommenderThemer> recommenderThemerProvider;

    private RecommenderGenieDayModule_ProvideCacheTTLInSeconds$recommender_lib_releaseFactory(RecommenderGenieDayModule recommenderGenieDayModule, j<RecommenderThemer> jVar) {
        this.module = recommenderGenieDayModule;
        this.recommenderThemerProvider = jVar;
    }

    public static RecommenderGenieDayModule_ProvideCacheTTLInSeconds$recommender_lib_releaseFactory create(RecommenderGenieDayModule recommenderGenieDayModule, j<RecommenderThemer> jVar) {
        return new RecommenderGenieDayModule_ProvideCacheTTLInSeconds$recommender_lib_releaseFactory(recommenderGenieDayModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m114get() {
        return Integer.valueOf(this.module.provideCacheTTLInSeconds$recommender_lib_release((RecommenderThemer) this.recommenderThemerProvider.get()));
    }
}
