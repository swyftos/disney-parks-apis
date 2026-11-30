package com.disney.wdpro.ma.support.facility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.facility.transformer.FacilityToMAFacilityTransformer;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes17.dex */
public final class MAFacilityRepositoryImpl_Factory implements e<MAFacilityRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<FacilityToMAFacilityTransformer> facilityTransformerProvider;

    private MAFacilityRepositoryImpl_Factory(j<m> jVar, j<FacilityToMAFacilityTransformer> jVar2, j<o> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTransformerProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static MAFacilityRepositoryImpl_Factory create(j<m> jVar, j<FacilityToMAFacilityTransformer> jVar2, j<o> jVar3) {
        return new MAFacilityRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MAFacilityRepositoryImpl newInstance(m mVar, FacilityToMAFacilityTransformer facilityToMAFacilityTransformer, o oVar) {
        return new MAFacilityRepositoryImpl(mVar, facilityToMAFacilityTransformer, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityRepositoryImpl m14get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (FacilityToMAFacilityTransformer) this.facilityTransformerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
