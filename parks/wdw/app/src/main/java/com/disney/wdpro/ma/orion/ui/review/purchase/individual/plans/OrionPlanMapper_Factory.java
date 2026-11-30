package com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.plans.OrionPlanDescriptionTemplatesRepository;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPlanMapper_Factory implements e<OrionPlanMapper> {
    private final j<o> crashHelperProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<OrionPlanDescriptionTemplatesRepository> planDescriptionTemplatesRepositoryProvider;

    private OrionPlanMapper_Factory(j<m> jVar, j<o> jVar2, j<OrionPlanDescriptionTemplatesRepository> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.planDescriptionTemplatesRepositoryProvider = jVar3;
    }

    public static OrionPlanMapper_Factory create(j<m> jVar, j<o> jVar2, j<OrionPlanDescriptionTemplatesRepository> jVar3) {
        return new OrionPlanMapper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionPlanMapper newInstance(m mVar, o oVar, OrionPlanDescriptionTemplatesRepository orionPlanDescriptionTemplatesRepository) {
        return new OrionPlanMapper(mVar, oVar, orionPlanDescriptionTemplatesRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPlanMapper m913get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (OrionPlanDescriptionTemplatesRepository) this.planDescriptionTemplatesRepositoryProvider.get());
    }
}
