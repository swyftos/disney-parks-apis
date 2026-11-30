package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionRecommenderMapProvider;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;
import com.disney.wdpro.recommender.domain.OrionMapDataToMapDataResultMapper;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g9 implements tk0.e<OrionRecommenderMapProvider> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<OrionMapDataToMapDataResultMapper> mapDataResultMapperProvider;
    private final c9 module;
    private final tk0.j<RecommenderMapDetailsProvider> recommenderMapProvider;

    private g9(c9 c9Var, tk0.j<RecommenderMapDetailsProvider> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<OrionMapDataToMapDataResultMapper> jVar3) {
        this.module = c9Var;
        this.recommenderMapProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapDataResultMapperProvider = jVar3;
    }

    public static g9 a(c9 c9Var, tk0.j<RecommenderMapDetailsProvider> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<OrionMapDataToMapDataResultMapper> jVar3) {
        return new g9(c9Var, jVar, jVar2, jVar3);
    }

    public static OrionRecommenderMapProvider c(c9 c9Var, RecommenderMapDetailsProvider recommenderMapDetailsProvider, com.disney.wdpro.analytics.o oVar, OrionMapDataToMapDataResultMapper orionMapDataToMapDataResultMapper) {
        return (OrionRecommenderMapProvider) tk0.i.e(c9Var.d(recommenderMapDetailsProvider, oVar, orionMapDataToMapDataResultMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionRecommenderMapProvider get() {
        return c(this.module, (RecommenderMapDetailsProvider) this.recommenderMapProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionMapDataToMapDataResultMapper) this.mapDataResultMapperProvider.get());
    }
}
