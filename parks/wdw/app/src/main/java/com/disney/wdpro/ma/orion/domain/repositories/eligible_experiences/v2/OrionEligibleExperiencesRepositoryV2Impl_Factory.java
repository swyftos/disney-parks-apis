package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import jm0.e;
import jm0.j;
import oo.e0;
import oo.m;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionEligibleExperiencesRepositoryV2Impl_Factory implements e<OrionEligibleExperiencesRepositoryV2Impl> {
    private final j<o> crashHelperProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<e0> facilitySchedulesRepositoryProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private OrionEligibleExperiencesRepositoryV2Impl_Factory(j<m> jVar, j<e0> jVar2, j<OrionDestination> jVar3, j<o> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.facilitySchedulesRepositoryProvider = jVar2;
        this.orionDestinationProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static OrionEligibleExperiencesRepositoryV2Impl_Factory create(j<m> jVar, j<e0> jVar2, j<OrionDestination> jVar3, j<o> jVar4) {
        return new OrionEligibleExperiencesRepositoryV2Impl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionEligibleExperiencesRepositoryV2Impl newInstance(m mVar, e0 e0Var, OrionDestination orionDestination, o oVar) {
        return new OrionEligibleExperiencesRepositoryV2Impl(mVar, e0Var, orionDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesRepositoryV2Impl m31get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (e0) this.facilitySchedulesRepositoryProvider.get(), (OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
