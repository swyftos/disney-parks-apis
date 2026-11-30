package com.disney.wdpro.recommender.cms.recommended_activities;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderRAContentDAO_Factory implements e<RecommenderRAContentDAO> {
    private final j<ModelMapper<RecommenderRAContentMapper.InputRecommendedActivities, RecommenderRAActivityContent>> contentMapperProvider;
    private final j<w> databaseProvider;
    private final j<String> merlinContentIdProvider;

    private RecommenderRAContentDAO_Factory(j<w> jVar, j<String> jVar2, j<ModelMapper<RecommenderRAContentMapper.InputRecommendedActivities, RecommenderRAActivityContent>> jVar3) {
        this.databaseProvider = jVar;
        this.merlinContentIdProvider = jVar2;
        this.contentMapperProvider = jVar3;
    }

    public static RecommenderRAContentDAO_Factory create(j<w> jVar, j<String> jVar2, j<ModelMapper<RecommenderRAContentMapper.InputRecommendedActivities, RecommenderRAActivityContent>> jVar3) {
        return new RecommenderRAContentDAO_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderRAContentDAO newInstance(w wVar, String str, ModelMapper<RecommenderRAContentMapper.InputRecommendedActivities, RecommenderRAActivityContent> modelMapper) {
        return new RecommenderRAContentDAO(wVar, str, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderRAContentDAO m31get() {
        return newInstance((w) this.databaseProvider.get(), (String) this.merlinContentIdProvider.get(), (ModelMapper) this.contentMapperProvider.get());
    }
}
