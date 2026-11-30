package vv;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.das.api.config.DasApiConfigProviderImpl;
import com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<e> {
    private final j<DasActiveEntitlementsRepository> activeEntitlementsRepositoryProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<c> cardMapperProvider;
    private final j<n> crashHelperProvider;
    private final j<DasApiConfigProviderImpl> dasApiConfigProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<HkdlDasFacilityLookup> hkdlDasFacilityLookupProvider;

    private f(j<AuthenticationManager> jVar, j<DasActiveEntitlementsRepository> jVar2, j<MAFacilityRepository> jVar3, j<HkdlDasFacilityLookup> jVar4, j<c> jVar5, j<n> jVar6, j<DasApiConfigProviderImpl> jVar7) {
        this.authenticationManagerProvider = jVar;
        this.activeEntitlementsRepositoryProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.hkdlDasFacilityLookupProvider = jVar4;
        this.cardMapperProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.dasApiConfigProvider = jVar7;
    }

    public static f a(j<AuthenticationManager> jVar, j<DasActiveEntitlementsRepository> jVar2, j<MAFacilityRepository> jVar3, j<HkdlDasFacilityLookup> jVar4, j<c> jVar5, j<n> jVar6, j<DasApiConfigProviderImpl> jVar7) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static e c(AuthenticationManager authenticationManager, DasActiveEntitlementsRepository dasActiveEntitlementsRepository, MAFacilityRepository mAFacilityRepository, HkdlDasFacilityLookup hkdlDasFacilityLookup, c cVar, n nVar, DasApiConfigProviderImpl dasApiConfigProviderImpl) {
        return new e(authenticationManager, dasActiveEntitlementsRepository, mAFacilityRepository, hkdlDasFacilityLookup, cVar, nVar, dasApiConfigProviderImpl);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get(), (DasActiveEntitlementsRepository) this.activeEntitlementsRepositoryProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (HkdlDasFacilityLookup) this.hkdlDasFacilityLookupProvider.get(), (c) this.cardMapperProvider.get(), (n) this.crashHelperProvider.get(), (DasApiConfigProviderImpl) this.dasApiConfigProvider.get());
    }
}
