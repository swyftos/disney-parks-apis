package com.disney.wdpro.ma.das.ui.booking;

import com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingFlowViewModel_Factory implements dl0.e<DasBookingFlowViewModel> {
    private final j<DasPartyRepository> partyRepositoryProvider;
    private final j<DasSelectedPartyCache> selectedPartyCacheProvider;
    private final j<FdsUserEligibilityCache> userEligibilityCacheProvider;
    private final j<DasUserEligibilityRepository> userEligibilityRepositoryProvider;

    private DasBookingFlowViewModel_Factory(j<DasPartyRepository> jVar, j<DasSelectedPartyCache> jVar2, j<DasUserEligibilityRepository> jVar3, j<FdsUserEligibilityCache> jVar4) {
        this.partyRepositoryProvider = jVar;
        this.selectedPartyCacheProvider = jVar2;
        this.userEligibilityRepositoryProvider = jVar3;
        this.userEligibilityCacheProvider = jVar4;
    }

    public static DasBookingFlowViewModel_Factory create(j<DasPartyRepository> jVar, j<DasSelectedPartyCache> jVar2, j<DasUserEligibilityRepository> jVar3, j<FdsUserEligibilityCache> jVar4) {
        return new DasBookingFlowViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasBookingFlowViewModel newInstance(DasPartyRepository dasPartyRepository, DasSelectedPartyCache dasSelectedPartyCache, DasUserEligibilityRepository dasUserEligibilityRepository, FdsUserEligibilityCache fdsUserEligibilityCache) {
        return new DasBookingFlowViewModel(dasPartyRepository, dasSelectedPartyCache, dasUserEligibilityRepository, fdsUserEligibilityCache);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingFlowViewModel m63get() {
        return newInstance((DasPartyRepository) this.partyRepositoryProvider.get(), (DasSelectedPartyCache) this.selectedPartyCacheProvider.get(), (DasUserEligibilityRepository) this.userEligibilityRepositoryProvider.get(), (FdsUserEligibilityCache) this.userEligibilityCacheProvider.get());
    }
}
