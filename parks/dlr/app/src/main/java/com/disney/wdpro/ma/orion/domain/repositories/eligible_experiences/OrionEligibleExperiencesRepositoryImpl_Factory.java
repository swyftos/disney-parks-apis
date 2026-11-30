package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.support.facility.transformer.FacilityToMAFacilityTransformer;
import tk0.e;
import tk0.j;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEligibleExperiencesRepositoryImpl_Factory implements e<OrionEligibleExperiencesRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<c0> facilitySchedulesRepositoryProvider;
    private final j<FacilityToMAFacilityTransformer> facilityToMAFacilityTransformerProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private OrionEligibleExperiencesRepositoryImpl_Factory(j<l> jVar, j<c0> jVar2, j<FacilityToMAFacilityTransformer> jVar3, j<OrionDestination> jVar4, j<o> jVar5) {
        this.facilityRepositoryProvider = jVar;
        this.facilitySchedulesRepositoryProvider = jVar2;
        this.facilityToMAFacilityTransformerProvider = jVar3;
        this.orionDestinationProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OrionEligibleExperiencesRepositoryImpl_Factory create(j<l> jVar, j<c0> jVar2, j<FacilityToMAFacilityTransformer> jVar3, j<OrionDestination> jVar4, j<o> jVar5) {
        return new OrionEligibleExperiencesRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionEligibleExperiencesRepositoryImpl newInstance(l lVar, c0 c0Var, FacilityToMAFacilityTransformer facilityToMAFacilityTransformer, OrionDestination orionDestination, o oVar) {
        return new OrionEligibleExperiencesRepositoryImpl(lVar, c0Var, facilityToMAFacilityTransformer, orionDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesRepositoryImpl m29get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (c0) this.facilitySchedulesRepositoryProvider.get(), (FacilityToMAFacilityTransformer) this.facilityToMAFacilityTransformerProvider.get(), (OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
