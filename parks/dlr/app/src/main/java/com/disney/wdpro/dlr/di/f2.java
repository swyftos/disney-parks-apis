package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.key.oauth.OAuthKeyListener;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.photopasslib.authentication.PhotoPassOAuthListener;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.listeners.AffiliationsUpdater;
import com.disney.wdpro.sag.authentication.ScanAndGoAuthListener;
import java.util.Optional;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f2 implements tk0.e<OAuthNotifier> {
    private final tk0.j<AffiliationsUpdater> affiliationsUpdaterProvider;
    private final tk0.j<a60.a> analyticsCacheUiPreferenceProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.support.badging.w> badgeRefreshServiceProvider;
    private final tk0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.util.a> cbAuthNotifierProvider;
    private final tk0.j<com.disney.wdpro.dash.util.d> cbAuthStorageProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> dashSecureManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final tk0.j<kotlinx.coroutines.l0> mainDispatcherProvider;
    private final tk0.j<MbleManager> managerProvider;
    private final tk0.j<com.disney.wdpro.park.adobe.q> mobileAdobeCampaignHelperProvider;
    private final a1 module;
    private final tk0.j<OAuthKeyListener> oAuthKeyListenerProvider;
    private final tk0.j<com.disney.wdpro.park.onetrust.e> oneTrustManagerProvider;
    private final tk0.j<PhotoPassOAuthListener> photoPassOAuthListenerProvider;
    private final tk0.j<com.disney.wdpro.support.badging.x> pushRegistrationProvider;
    private final tk0.j<ScanAndGoAuthListener> scanAndGoAuthListenerProvider;
    private final tk0.j<com.disney.wdpro.park.contentsquare.l> screenReporterOAuthListenerProvider;
    private final tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManagerProvider;
    private final tk0.j<com.disney.wdpro.park.domain.interactors.e> validateGuestMapPermissionInteractorProvider;

    private f2(a1 a1Var, tk0.j<a60.a> jVar, tk0.j<AffiliationsUpdater> jVar2, tk0.j<PhotoPassOAuthListener> jVar3, tk0.j<com.disney.wdpro.support.badging.x> jVar4, tk0.j<com.disney.wdpro.park.adobe.q> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<com.disney.wdpro.park.braze.c> jVar7, tk0.j<com.disney.wdpro.analytics.o> jVar8, tk0.j<ScanAndGoAuthListener> jVar9, tk0.j<OAuthKeyListener> jVar10, tk0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar11, tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar12, tk0.j<com.disney.wdpro.commons.i18n.a> jVar13, tk0.j<com.disney.wdpro.dash.util.a> jVar14, tk0.j<com.disney.wdpro.park.domain.interactors.e> jVar15, tk0.j<com.disney.wdpro.park.onetrust.e> jVar16, tk0.j<com.disney.wdpro.dash.util.d> jVar17, tk0.j<com.disney.wdpro.support.badging.w> jVar18, tk0.j<kotlinx.coroutines.l0> jVar19, tk0.j<com.disney.wdpro.park.contentsquare.l> jVar20, tk0.j<MbleManager> jVar21) {
        this.module = a1Var;
        this.analyticsCacheUiPreferenceProvider = jVar;
        this.affiliationsUpdaterProvider = jVar2;
        this.photoPassOAuthListenerProvider = jVar3;
        this.pushRegistrationProvider = jVar4;
        this.mobileAdobeCampaignHelperProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.brazeHelperProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.scanAndGoAuthListenerProvider = jVar9;
        this.oAuthKeyListenerProvider = jVar10;
        this.dashSecureManagerProvider = jVar11;
        this.subscriptionListsManagerProvider = jVar12;
        this.disneyLocaleProvider = jVar13;
        this.cbAuthNotifierProvider = jVar14;
        this.validateGuestMapPermissionInteractorProvider = jVar15;
        this.oneTrustManagerProvider = jVar16;
        this.cbAuthStorageProvider = jVar17;
        this.badgeRefreshServiceProvider = jVar18;
        this.mainDispatcherProvider = jVar19;
        this.screenReporterOAuthListenerProvider = jVar20;
        this.managerProvider = jVar21;
    }

    public static f2 a(a1 a1Var, tk0.j<a60.a> jVar, tk0.j<AffiliationsUpdater> jVar2, tk0.j<PhotoPassOAuthListener> jVar3, tk0.j<com.disney.wdpro.support.badging.x> jVar4, tk0.j<com.disney.wdpro.park.adobe.q> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<com.disney.wdpro.park.braze.c> jVar7, tk0.j<com.disney.wdpro.analytics.o> jVar8, tk0.j<ScanAndGoAuthListener> jVar9, tk0.j<OAuthKeyListener> jVar10, tk0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar11, tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar12, tk0.j<com.disney.wdpro.commons.i18n.a> jVar13, tk0.j<com.disney.wdpro.dash.util.a> jVar14, tk0.j<com.disney.wdpro.park.domain.interactors.e> jVar15, tk0.j<com.disney.wdpro.park.onetrust.e> jVar16, tk0.j<com.disney.wdpro.dash.util.d> jVar17, tk0.j<com.disney.wdpro.support.badging.w> jVar18, tk0.j<kotlinx.coroutines.l0> jVar19, tk0.j<com.disney.wdpro.park.contentsquare.l> jVar20, tk0.j<MbleManager> jVar21) {
        return new f2(a1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21);
    }

    public static OAuthNotifier c(a1 a1Var, a60.a aVar, AffiliationsUpdater affiliationsUpdater, PhotoPassOAuthListener photoPassOAuthListener, com.disney.wdpro.support.badging.x xVar, com.disney.wdpro.park.adobe.q qVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.park.braze.c cVar, com.disney.wdpro.analytics.o oVar, ScanAndGoAuthListener scanAndGoAuthListener, OAuthKeyListener oAuthKeyListener, Optional<com.disney.wdpro.dash.dash_secure.k> optional, com.disney.wdpro.ref_unify_messaging.manager.a aVar2, com.disney.wdpro.commons.i18n.a aVar3, com.disney.wdpro.dash.util.a aVar4, com.disney.wdpro.park.domain.interactors.e eVar, com.disney.wdpro.park.onetrust.e eVar2, com.disney.wdpro.dash.util.d dVar, Provider<com.disney.wdpro.support.badging.w> provider, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.park.contentsquare.l lVar, MbleManager mbleManager) {
        return (OAuthNotifier) tk0.i.e(a1Var.G(aVar, affiliationsUpdater, photoPassOAuthListener, xVar, qVar, fVar, cVar, oVar, scanAndGoAuthListener, oAuthKeyListener, optional, aVar2, aVar3, aVar4, eVar, eVar2, dVar, provider, l0Var, lVar, mbleManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OAuthNotifier get() {
        return c(this.module, (a60.a) this.analyticsCacheUiPreferenceProvider.get(), (AffiliationsUpdater) this.affiliationsUpdaterProvider.get(), (PhotoPassOAuthListener) this.photoPassOAuthListenerProvider.get(), (com.disney.wdpro.support.badging.x) this.pushRegistrationProvider.get(), (com.disney.wdpro.park.adobe.q) this.mobileAdobeCampaignHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (ScanAndGoAuthListener) this.scanAndGoAuthListenerProvider.get(), (OAuthKeyListener) this.oAuthKeyListenerProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (com.disney.wdpro.ref_unify_messaging.manager.a) this.subscriptionListsManagerProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (com.disney.wdpro.dash.util.a) this.cbAuthNotifierProvider.get(), (com.disney.wdpro.park.domain.interactors.e) this.validateGuestMapPermissionInteractorProvider.get(), (com.disney.wdpro.park.onetrust.e) this.oneTrustManagerProvider.get(), (com.disney.wdpro.dash.util.d) this.cbAuthStorageProvider.get(), this.badgeRefreshServiceProvider, (kotlinx.coroutines.l0) this.mainDispatcherProvider.get(), (com.disney.wdpro.park.contentsquare.l) this.screenReporterOAuthListenerProvider.get(), (MbleManager) this.managerProvider.get());
    }
}
