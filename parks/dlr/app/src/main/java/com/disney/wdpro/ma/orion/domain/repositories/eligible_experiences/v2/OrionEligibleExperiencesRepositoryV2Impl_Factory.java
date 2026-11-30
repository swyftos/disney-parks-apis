package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEligibleExperiencesRepositoryV2Impl_Factory implements e<OrionEligibleExperiencesRepositoryV2Impl> {
    private final j<o> crashHelperProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<c0> facilitySchedulesRepositoryProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private OrionEligibleExperiencesRepositoryV2Impl_Factory(j<l> jVar, j<c0> jVar2, j<OrionDestination> jVar3, j<o> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.facilitySchedulesRepositoryProvider = jVar2;
        this.orionDestinationProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static OrionEligibleExperiencesRepositoryV2Impl_Factory create(j<l> jVar, j<c0> jVar2, j<OrionDestination> jVar3, j<o> jVar4) {
        return new OrionEligibleExperiencesRepositoryV2Impl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionEligibleExperiencesRepositoryV2Impl newInstance(l lVar, c0 c0Var, OrionDestination orionDestination, o oVar) {
        return new OrionEligibleExperiencesRepositoryV2Impl(lVar, c0Var, orionDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesRepositoryV2Impl m31get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (c0) this.facilitySchedulesRepositoryProvider.get(), (OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
