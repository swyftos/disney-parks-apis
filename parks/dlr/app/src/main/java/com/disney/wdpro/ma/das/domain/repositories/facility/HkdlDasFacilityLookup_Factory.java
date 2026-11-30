package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class HkdlDasFacilityLookup_Factory implements e<HkdlDasFacilityLookup> {
    private final j<o> crashHelperProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<l> legacyFacilityRepositoryProvider;

    private HkdlDasFacilityLookup_Factory(j<MAFacilityRepository> jVar, j<l> jVar2, j<o> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.legacyFacilityRepositoryProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static HkdlDasFacilityLookup_Factory create(j<MAFacilityRepository> jVar, j<l> jVar2, j<o> jVar3) {
        return new HkdlDasFacilityLookup_Factory(jVar, jVar2, jVar3);
    }

    public static HkdlDasFacilityLookup newInstance(MAFacilityRepository mAFacilityRepository, l lVar, o oVar) {
        return new HkdlDasFacilityLookup(mAFacilityRepository, lVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HkdlDasFacilityLookup m270get() {
        return newInstance((MAFacilityRepository) this.facilityRepositoryProvider.get(), (l) this.legacyFacilityRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
