package com.disney.wdpro.recommender.cms.passes.plan_data;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderPlanDataContentMapper_Factory implements e<RecommenderPlanDataContentMapper> {
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private RecommenderPlanDataContentMapper_Factory(j<MAParkAppConfiguration> jVar) {
        this.parkAppConfigurationProvider = jVar;
    }

    public static RecommenderPlanDataContentMapper_Factory create(j<MAParkAppConfiguration> jVar) {
        return new RecommenderPlanDataContentMapper_Factory(jVar);
    }

    public static RecommenderPlanDataContentMapper newInstance(MAParkAppConfiguration mAParkAppConfiguration) {
        return new RecommenderPlanDataContentMapper(mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPlanDataContentMapper m19get() {
        return newInstance((MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
