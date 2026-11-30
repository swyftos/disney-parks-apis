package com.disney.wdpro.ma.support.facility;

import com.disney.wdpro.ma.support.facility.transformer.FacilityToMAFacilityTransformer;
import dl0.e;
import dl0.j;
import js.m;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class MAFacilityRepositoryImpl_Factory implements e<MAFacilityRepositoryImpl> {
    private final j<n> crashHelperProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<FacilityToMAFacilityTransformer> facilityTransformerProvider;

    private MAFacilityRepositoryImpl_Factory(j<m> jVar, j<FacilityToMAFacilityTransformer> jVar2, j<n> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTransformerProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static MAFacilityRepositoryImpl_Factory create(j<m> jVar, j<FacilityToMAFacilityTransformer> jVar2, j<n> jVar3) {
        return new MAFacilityRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MAFacilityRepositoryImpl newInstance(m mVar, FacilityToMAFacilityTransformer facilityToMAFacilityTransformer, n nVar) {
        return new MAFacilityRepositoryImpl(mVar, facilityToMAFacilityTransformer, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityRepositoryImpl m12get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (FacilityToMAFacilityTransformer) this.facilityTransformerProvider.get(), (n) this.crashHelperProvider.get());
    }
}
