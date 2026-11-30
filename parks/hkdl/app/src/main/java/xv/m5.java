package xv;

import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.cache.FdsUserEligibilityCache;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m5 implements dl0.e<HKDLOAuthNotifier> {
    private final dl0.j<o60.a> analyticsCacheUiPreferenceProvider;
    private final dl0.j<a30.a> apptentiveCustomDataFieldHandlerProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<c10.c> brazeHelperProvider;
    private final dl0.j<kp.a> cbAuthNotifierProvider;
    private final dl0.j<kp.d> cbAuthStorageProvider;
    private final dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> dashSecureManagerProvider;
    private final dl0.j<so.a> disneyLocaleProvider;
    private final dl0.j<FdsUserEligibilityCache> fdsUserEligibilityCacheProvider;
    private final dl0.j<pv.f> hkdlAdobeOAuthListenerProvider;
    private final dl0.j<o20.f> locationUpdateDelegateProvider;
    private final dl0.j<kotlinx.coroutines.l0> mainDispatcherProvider;
    private final e5 module;
    private final dl0.j<pv.b0> screenReporterOAuthListenerProvider;
    private final dl0.j<r60.a> subscriptionListsManagerProvider;

    private m5(e5 e5Var, dl0.j<AuthenticationManager> jVar, dl0.j<c10.c> jVar2, dl0.j<pv.f> jVar3, dl0.j<so.a> jVar4, dl0.j<a30.a> jVar5, dl0.j<pv.b0> jVar6, dl0.j<o20.f> jVar7, dl0.j<o60.a> jVar8, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar9, dl0.j<r60.a> jVar10, dl0.j<kp.a> jVar11, dl0.j<kp.d> jVar12, dl0.j<FdsUserEligibilityCache> jVar13, dl0.j<kotlinx.coroutines.l0> jVar14) {
        this.module = e5Var;
        this.authenticationManagerProvider = jVar;
        this.brazeHelperProvider = jVar2;
        this.hkdlAdobeOAuthListenerProvider = jVar3;
        this.disneyLocaleProvider = jVar4;
        this.apptentiveCustomDataFieldHandlerProvider = jVar5;
        this.screenReporterOAuthListenerProvider = jVar6;
        this.locationUpdateDelegateProvider = jVar7;
        this.analyticsCacheUiPreferenceProvider = jVar8;
        this.dashSecureManagerProvider = jVar9;
        this.subscriptionListsManagerProvider = jVar10;
        this.cbAuthNotifierProvider = jVar11;
        this.cbAuthStorageProvider = jVar12;
        this.fdsUserEligibilityCacheProvider = jVar13;
        this.mainDispatcherProvider = jVar14;
    }

    public static m5 a(e5 e5Var, dl0.j<AuthenticationManager> jVar, dl0.j<c10.c> jVar2, dl0.j<pv.f> jVar3, dl0.j<so.a> jVar4, dl0.j<a30.a> jVar5, dl0.j<pv.b0> jVar6, dl0.j<o20.f> jVar7, dl0.j<o60.a> jVar8, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar9, dl0.j<r60.a> jVar10, dl0.j<kp.a> jVar11, dl0.j<kp.d> jVar12, dl0.j<FdsUserEligibilityCache> jVar13, dl0.j<kotlinx.coroutines.l0> jVar14) {
        return new m5(e5Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static HKDLOAuthNotifier c(e5 e5Var, AuthenticationManager authenticationManager, c10.c cVar, pv.f fVar, so.a aVar, a30.a aVar2, pv.b0 b0Var, o20.f fVar2, o60.a aVar3, Optional<com.disney.wdpro.dash.dash_secure.h> optional, r60.a aVar4, kp.a aVar5, kp.d dVar, FdsUserEligibilityCache fdsUserEligibilityCache, kotlinx.coroutines.l0 l0Var) {
        return (HKDLOAuthNotifier) dl0.i.e(e5Var.h(authenticationManager, cVar, fVar, aVar, aVar2, b0Var, fVar2, aVar3, optional, aVar4, aVar5, dVar, fdsUserEligibilityCache, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HKDLOAuthNotifier get() {
        return c(this.module, (AuthenticationManager) this.authenticationManagerProvider.get(), (c10.c) this.brazeHelperProvider.get(), (pv.f) this.hkdlAdobeOAuthListenerProvider.get(), (so.a) this.disneyLocaleProvider.get(), (a30.a) this.apptentiveCustomDataFieldHandlerProvider.get(), (pv.b0) this.screenReporterOAuthListenerProvider.get(), (o20.f) this.locationUpdateDelegateProvider.get(), (o60.a) this.analyticsCacheUiPreferenceProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (r60.a) this.subscriptionListsManagerProvider.get(), (kp.a) this.cbAuthNotifierProvider.get(), (kp.d) this.cbAuthStorageProvider.get(), (FdsUserEligibilityCache) this.fdsUserEligibilityCacheProvider.get(), (kotlinx.coroutines.l0) this.mainDispatcherProvider.get());
    }
}
