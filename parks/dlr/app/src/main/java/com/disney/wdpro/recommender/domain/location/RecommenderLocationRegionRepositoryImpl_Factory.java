package com.disney.wdpro.recommender.domain.location;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderLocationRegionRepositoryImpl_Factory implements e<RecommenderLocationRegionRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<DisneyLocationRegionsMonitor> locationsRegionMonitorProvider;

    private RecommenderLocationRegionRepositoryImpl_Factory(j<DisneyLocationRegionsMonitor> jVar, j<o> jVar2) {
        this.locationsRegionMonitorProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RecommenderLocationRegionRepositoryImpl_Factory create(j<DisneyLocationRegionsMonitor> jVar, j<o> jVar2) {
        return new RecommenderLocationRegionRepositoryImpl_Factory(jVar, jVar2);
    }

    public static RecommenderLocationRegionRepositoryImpl newInstance(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, o oVar) {
        return new RecommenderLocationRegionRepositoryImpl(disneyLocationRegionsMonitor, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderLocationRegionRepositoryImpl m299get() {
        return newInstance((DisneyLocationRegionsMonitor) this.locationsRegionMonitorProvider.get(), (o) this.crashHelperProvider.get());
    }
}
