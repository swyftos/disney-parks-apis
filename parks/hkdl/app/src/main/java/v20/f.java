package v20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import dl0.j;
import e20.h;
import js.q;
import kotlinx.coroutines.l0;
import m10.i;
import q70.t;
import w00.f6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class f implements dl0.e<e> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<t> badgeCounterViewModelProvider;
    private final j<c10.c> brazeHelperProvider;
    private final j<i> dashboardProvider;
    private final j<js.j> experienceRepositoryProvider;
    private final j<qo.a> featureFlagDataHandlerProvider;
    private final j<q> finderConfigurationRepositoryProvider;
    private final j<h> healthCheckStateHelperProvider;
    private final j<HubCampaignUserPreferencesManager> hubCampaignUserPreferencesManagerProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<s20.a> moreFeatureItemsProvider;
    private final j<p000p20.e> photoPassManagerProvider;
    private final j<f6> profileParksProvider;

    private f(j<AuthenticationManager> jVar, j<qm.j> jVar2, j<t> jVar3, j<p000p20.e> jVar4, j<i> jVar5, j<s20.a> jVar6, j<q> jVar7, j<h> jVar8, j<HubCampaignUserPreferencesManager> jVar9, j<f6> jVar10, j<js.j> jVar11, j<c10.c> jVar12, j<l0> jVar13, j<l0> jVar14, j<qo.a> jVar15) {
        this.authenticationManagerProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.badgeCounterViewModelProvider = jVar3;
        this.photoPassManagerProvider = jVar4;
        this.dashboardProvider = jVar5;
        this.moreFeatureItemsProvider = jVar6;
        this.finderConfigurationRepositoryProvider = jVar7;
        this.healthCheckStateHelperProvider = jVar8;
        this.hubCampaignUserPreferencesManagerProvider = jVar9;
        this.profileParksProvider = jVar10;
        this.experienceRepositoryProvider = jVar11;
        this.brazeHelperProvider = jVar12;
        this.ioDispatcherProvider = jVar13;
        this.mainDispatcherProvider = jVar14;
        this.featureFlagDataHandlerProvider = jVar15;
    }

    public static f a(j<AuthenticationManager> jVar, j<qm.j> jVar2, j<t> jVar3, j<p000p20.e> jVar4, j<i> jVar5, j<s20.a> jVar6, j<q> jVar7, j<h> jVar8, j<HubCampaignUserPreferencesManager> jVar9, j<f6> jVar10, j<js.j> jVar11, j<c10.c> jVar12, j<l0> jVar13, j<l0> jVar14, j<qo.a> jVar15) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static e c(AuthenticationManager authenticationManager, qm.j jVar, t tVar, p000p20.e eVar, i iVar, s20.a aVar, q qVar, h hVar, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, f6 f6Var, js.j jVar2, c10.c cVar, l0 l0Var, l0 l0Var2) {
        return new e(authenticationManager, jVar, tVar, eVar, iVar, aVar, qVar, hVar, hubCampaignUserPreferencesManager, f6Var, jVar2, cVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        e eVarC = c((AuthenticationManager) this.authenticationManagerProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (t) this.badgeCounterViewModelProvider.get(), (p000p20.e) this.photoPassManagerProvider.get(), (i) this.dashboardProvider.get(), (s20.a) this.moreFeatureItemsProvider.get(), (q) this.finderConfigurationRepositoryProvider.get(), (h) this.healthCheckStateHelperProvider.get(), (HubCampaignUserPreferencesManager) this.hubCampaignUserPreferencesManagerProvider.get(), (f6) this.profileParksProvider.get(), (js.j) this.experienceRepositoryProvider.get(), (c10.c) this.brazeHelperProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
        g.a(eVarC, (qo.a) this.featureFlagDataHandlerProvider.get());
        return eVarC;
    }
}
