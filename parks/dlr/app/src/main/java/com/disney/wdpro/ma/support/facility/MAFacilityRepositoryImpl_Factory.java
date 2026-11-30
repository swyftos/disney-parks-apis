package com.disney.wdpro.ma.support.facility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.facility.transformer.FacilityToMAFacilityTransformer;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
public final class MAFacilityRepositoryImpl_Factory implements e<MAFacilityRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<FacilityToMAFacilityTransformer> facilityTransformerProvider;

    private MAFacilityRepositoryImpl_Factory(j<l> jVar, j<FacilityToMAFacilityTransformer> jVar2, j<o> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTransformerProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static MAFacilityRepositoryImpl_Factory create(j<l> jVar, j<FacilityToMAFacilityTransformer> jVar2, j<o> jVar3) {
        return new MAFacilityRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MAFacilityRepositoryImpl newInstance(l lVar, FacilityToMAFacilityTransformer facilityToMAFacilityTransformer, o oVar) {
        return new MAFacilityRepositoryImpl(lVar, facilityToMAFacilityTransformer, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityRepositoryImpl m14get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (FacilityToMAFacilityTransformer) this.facilityTransformerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
