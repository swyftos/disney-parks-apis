package com.disney.wdpro.recommender.cms.passes.plan_data;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.RecommenderPlanDataData;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPlanDataDAO_Factory implements e<RecommenderPlanDataDAO> {
    private final j<f> authenticationManagerProvider;
    private final j<m> dbManagerProvider;
    private final j<String> expContentIdProvider;
    private final j<Gson> gsonProvider;
    private final j<ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent>> mapperProvider;
    private final j<n> parkAppConfigurationProvider;

    private RecommenderPlanDataDAO_Factory(j<Gson> jVar, j<String> jVar2, j<n> jVar3, j<ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent>> jVar4, j<m> jVar5, j<f> jVar6) {
        this.gsonProvider = jVar;
        this.expContentIdProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.mapperProvider = jVar4;
        this.dbManagerProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
    }

    public static RecommenderPlanDataDAO_Factory create(j<Gson> jVar, j<String> jVar2, j<n> jVar3, j<ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent>> jVar4, j<m> jVar5, j<f> jVar6) {
        return new RecommenderPlanDataDAO_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static RecommenderPlanDataDAO newInstance(Gson gson, String str, n nVar, ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent> modelMapper, m mVar, f fVar) {
        return new RecommenderPlanDataDAO(gson, str, nVar, modelMapper, mVar, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPlanDataDAO m21get() {
        return newInstance((Gson) this.gsonProvider.get(), (String) this.expContentIdProvider.get(), (n) this.parkAppConfigurationProvider.get(), (ModelMapper) this.mapperProvider.get(), (m) this.dbManagerProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
