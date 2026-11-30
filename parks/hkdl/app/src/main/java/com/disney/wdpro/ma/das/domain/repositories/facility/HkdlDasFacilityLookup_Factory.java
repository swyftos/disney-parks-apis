package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import dl0.e;
import dl0.j;
import js.m;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class HkdlDasFacilityLookup_Factory implements e<HkdlDasFacilityLookup> {
    private final j<n> crashHelperProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<m> legacyFacilityRepositoryProvider;

    private HkdlDasFacilityLookup_Factory(j<MAFacilityRepository> jVar, j<m> jVar2, j<n> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.legacyFacilityRepositoryProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static HkdlDasFacilityLookup_Factory create(j<MAFacilityRepository> jVar, j<m> jVar2, j<n> jVar3) {
        return new HkdlDasFacilityLookup_Factory(jVar, jVar2, jVar3);
    }

    public static HkdlDasFacilityLookup newInstance(MAFacilityRepository mAFacilityRepository, m mVar, n nVar) {
        return new HkdlDasFacilityLookup(mAFacilityRepository, mVar, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HkdlDasFacilityLookup m24get() {
        return newInstance((MAFacilityRepository) this.facilityRepositoryProvider.get(), (m) this.legacyFacilityRepositoryProvider.get(), (n) this.crashHelperProvider.get());
    }
}
