package com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.plans.OrionPlanDescriptionTemplatesRepository;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPlanMapper_Factory implements e<OrionPlanMapper> {
    private final j<o> crashHelperProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<OrionPlanDescriptionTemplatesRepository> planDescriptionTemplatesRepositoryProvider;

    private OrionPlanMapper_Factory(j<l> jVar, j<o> jVar2, j<OrionPlanDescriptionTemplatesRepository> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.planDescriptionTemplatesRepositoryProvider = jVar3;
    }

    public static OrionPlanMapper_Factory create(j<l> jVar, j<o> jVar2, j<OrionPlanDescriptionTemplatesRepository> jVar3) {
        return new OrionPlanMapper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionPlanMapper newInstance(l lVar, o oVar, OrionPlanDescriptionTemplatesRepository orionPlanDescriptionTemplatesRepository) {
        return new OrionPlanMapper(lVar, oVar, orionPlanDescriptionTemplatesRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPlanMapper m913get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (OrionPlanDescriptionTemplatesRepository) this.planDescriptionTemplatesRepositoryProvider.get());
    }
}
