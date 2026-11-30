package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.support.facility.transformer.FacilityToMAFacilityTransformer;
import jm0.e;
import jm0.j;
import oo.e0;
import oo.m;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionEligibleExperiencesRepositoryImpl_Factory implements e<OrionEligibleExperiencesRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<e0> facilitySchedulesRepositoryProvider;
    private final j<FacilityToMAFacilityTransformer> facilityToMAFacilityTransformerProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private OrionEligibleExperiencesRepositoryImpl_Factory(j<m> jVar, j<e0> jVar2, j<FacilityToMAFacilityTransformer> jVar3, j<OrionDestination> jVar4, j<o> jVar5) {
        this.facilityRepositoryProvider = jVar;
        this.facilitySchedulesRepositoryProvider = jVar2;
        this.facilityToMAFacilityTransformerProvider = jVar3;
        this.orionDestinationProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OrionEligibleExperiencesRepositoryImpl_Factory create(j<m> jVar, j<e0> jVar2, j<FacilityToMAFacilityTransformer> jVar3, j<OrionDestination> jVar4, j<o> jVar5) {
        return new OrionEligibleExperiencesRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionEligibleExperiencesRepositoryImpl newInstance(m mVar, e0 e0Var, FacilityToMAFacilityTransformer facilityToMAFacilityTransformer, OrionDestination orionDestination, o oVar) {
        return new OrionEligibleExperiencesRepositoryImpl(mVar, e0Var, facilityToMAFacilityTransformer, orionDestination, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesRepositoryImpl m29get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (e0) this.facilitySchedulesRepositoryProvider.get(), (FacilityToMAFacilityTransformer) this.facilityToMAFacilityTransformerProvider.get(), (OrionDestination) this.orionDestinationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
