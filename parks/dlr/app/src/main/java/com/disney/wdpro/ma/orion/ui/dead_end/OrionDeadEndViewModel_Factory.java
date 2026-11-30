package com.disney.wdpro.ma.orion.ui.dead_end;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.dead_end.OrionDeadEndScreenContentRepository;
import com.disney.wdpro.ma.orion.ui.dead_end.analytics.OrionDeadEndAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndViewModel_Factory implements e<OrionDeadEndViewModel> {
    private final j<OrionDeadEndAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionDeadEndScreenContentRepository> contentRepositoryProvider;
    private final j<x> timeProvider;

    private OrionDeadEndViewModel_Factory(j<OrionDeadEndScreenContentRepository> jVar, j<OrionDeadEndAnalyticsHelper> jVar2, j<x> jVar3) {
        this.contentRepositoryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static OrionDeadEndViewModel_Factory create(j<OrionDeadEndScreenContentRepository> jVar, j<OrionDeadEndAnalyticsHelper> jVar2, j<x> jVar3) {
        return new OrionDeadEndViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static OrionDeadEndViewModel newInstance(OrionDeadEndScreenContentRepository orionDeadEndScreenContentRepository, OrionDeadEndAnalyticsHelper orionDeadEndAnalyticsHelper, x xVar) {
        return new OrionDeadEndViewModel(orionDeadEndScreenContentRepository, orionDeadEndAnalyticsHelper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeadEndViewModel m181get() {
        return newInstance((OrionDeadEndScreenContentRepository) this.contentRepositoryProvider.get(), (OrionDeadEndAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
