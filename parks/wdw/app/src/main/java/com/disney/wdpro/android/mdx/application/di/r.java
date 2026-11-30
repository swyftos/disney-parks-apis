package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.key.oauth.OAuthKeyListener;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.photopasslib.authentication.PhotoPassOAuthListener;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.listeners.AffiliationsUpdater;
import com.disney.wdpro.sag.authentication.ScanAndGoAuthListener;
import java.util.Optional;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class r implements jm0.e<OAuthNotifier> {
    private final jm0.j<AffiliationsUpdater> affiliationsUpdaterProvider;
    private final jm0.j<m60.a> analyticsCacheUiPreferenceProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.support.badging.w> badgeRefreshServiceProvider;
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.util.a> cbAuthNotifierProvider;
    private final jm0.j<com.disney.wdpro.dash.util.d> cbAuthStorageProvider;
    private final jm0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> dashSecureManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final jm0.j<kotlinx.coroutines.l0> mainDispatcherProvider;
    private final jm0.j<MbleManager> managerProvider;
    private final jm0.j<com.disney.wdpro.park.adobe.q> mobileAdobeCampaignHelperProvider;
    private final d module;
    private final jm0.j<OAuthKeyListener> oAuthKeyListenerProvider;
    private final jm0.j<com.disney.wdpro.park.onetrust.e> oneTrustManagerProvider;
    private final jm0.j<PhotoPassOAuthListener> photoPassOAuthListenerProvider;
    private final jm0.j<com.disney.wdpro.support.badging.x> pushRegistrationProvider;
    private final jm0.j<ScanAndGoAuthListener> scanAndGoAuthListenerProvider;
    private final jm0.j<com.disney.wdpro.park.contentsquare.l> screenReporterOAuthListenerProvider;
    private final jm0.j<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManagerProvider;
    private final jm0.j<com.disney.wdpro.park.domain.interactors.e> validateGuestMapPermissionInteractorProvider;

    private r(d dVar, jm0.j<OAuthKeyListener> jVar, jm0.j<m60.a> jVar2, jm0.j<com.disney.wdpro.support.badging.x> jVar3, jm0.j<PhotoPassOAuthListener> jVar4, jm0.j<AffiliationsUpdater> jVar5, jm0.j<com.disney.wdpro.park.adobe.q> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<com.disney.wdpro.park.braze.c> jVar8, jm0.j<ScanAndGoAuthListener> jVar9, jm0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar10, jm0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar11, jm0.j<com.disney.wdpro.commons.i18n.a> jVar12, jm0.j<com.disney.wdpro.dash.util.a> jVar13, jm0.j<com.disney.wdpro.park.domain.interactors.e> jVar14, jm0.j<com.disney.wdpro.park.onetrust.e> jVar15, jm0.j<com.disney.wdpro.dash.util.d> jVar16, jm0.j<com.disney.wdpro.support.badging.w> jVar17, jm0.j<kotlinx.coroutines.l0> jVar18, jm0.j<com.disney.wdpro.park.contentsquare.l> jVar19, jm0.j<MbleManager> jVar20) {
        this.module = dVar;
        this.oAuthKeyListenerProvider = jVar;
        this.analyticsCacheUiPreferenceProvider = jVar2;
        this.pushRegistrationProvider = jVar3;
        this.photoPassOAuthListenerProvider = jVar4;
        this.affiliationsUpdaterProvider = jVar5;
        this.mobileAdobeCampaignHelperProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.brazeHelperProvider = jVar8;
        this.scanAndGoAuthListenerProvider = jVar9;
        this.dashSecureManagerProvider = jVar10;
        this.subscriptionListsManagerProvider = jVar11;
        this.disneyLocaleProvider = jVar12;
        this.cbAuthNotifierProvider = jVar13;
        this.validateGuestMapPermissionInteractorProvider = jVar14;
        this.oneTrustManagerProvider = jVar15;
        this.cbAuthStorageProvider = jVar16;
        this.badgeRefreshServiceProvider = jVar17;
        this.mainDispatcherProvider = jVar18;
        this.screenReporterOAuthListenerProvider = jVar19;
        this.managerProvider = jVar20;
    }

    public static r a(d dVar, jm0.j<OAuthKeyListener> jVar, jm0.j<m60.a> jVar2, jm0.j<com.disney.wdpro.support.badging.x> jVar3, jm0.j<PhotoPassOAuthListener> jVar4, jm0.j<AffiliationsUpdater> jVar5, jm0.j<com.disney.wdpro.park.adobe.q> jVar6, jm0.j<AuthenticationManager> jVar7, jm0.j<com.disney.wdpro.park.braze.c> jVar8, jm0.j<ScanAndGoAuthListener> jVar9, jm0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar10, jm0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar11, jm0.j<com.disney.wdpro.commons.i18n.a> jVar12, jm0.j<com.disney.wdpro.dash.util.a> jVar13, jm0.j<com.disney.wdpro.park.domain.interactors.e> jVar14, jm0.j<com.disney.wdpro.park.onetrust.e> jVar15, jm0.j<com.disney.wdpro.dash.util.d> jVar16, jm0.j<com.disney.wdpro.support.badging.w> jVar17, jm0.j<kotlinx.coroutines.l0> jVar18, jm0.j<com.disney.wdpro.park.contentsquare.l> jVar19, jm0.j<MbleManager> jVar20) {
        return new r(dVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static OAuthNotifier c(d dVar, OAuthKeyListener oAuthKeyListener, m60.a aVar, com.disney.wdpro.support.badging.x xVar, PhotoPassOAuthListener photoPassOAuthListener, AffiliationsUpdater affiliationsUpdater, com.disney.wdpro.park.adobe.q qVar, AuthenticationManager authenticationManager, com.disney.wdpro.park.braze.c cVar, ScanAndGoAuthListener scanAndGoAuthListener, Optional<com.disney.wdpro.dash.dash_secure.k> optional, com.disney.wdpro.ref_unify_messaging.manager.a aVar2, com.disney.wdpro.commons.i18n.a aVar3, com.disney.wdpro.dash.util.a aVar4, com.disney.wdpro.park.domain.interactors.e eVar, com.disney.wdpro.park.onetrust.e eVar2, com.disney.wdpro.dash.util.d dVar2, Provider<com.disney.wdpro.support.badging.w> provider, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.park.contentsquare.l lVar, MbleManager mbleManager) {
        return (OAuthNotifier) jm0.i.e(dVar.n(oAuthKeyListener, aVar, xVar, photoPassOAuthListener, affiliationsUpdater, qVar, authenticationManager, cVar, scanAndGoAuthListener, optional, aVar2, aVar3, aVar4, eVar, eVar2, dVar2, provider, l0Var, lVar, mbleManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OAuthNotifier get() {
        return c(this.module, (OAuthKeyListener) this.oAuthKeyListenerProvider.get(), (m60.a) this.analyticsCacheUiPreferenceProvider.get(), (com.disney.wdpro.support.badging.x) this.pushRegistrationProvider.get(), (PhotoPassOAuthListener) this.photoPassOAuthListenerProvider.get(), (AffiliationsUpdater) this.affiliationsUpdaterProvider.get(), (com.disney.wdpro.park.adobe.q) this.mobileAdobeCampaignHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (ScanAndGoAuthListener) this.scanAndGoAuthListenerProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (com.disney.wdpro.ref_unify_messaging.manager.a) this.subscriptionListsManagerProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (com.disney.wdpro.dash.util.a) this.cbAuthNotifierProvider.get(), (com.disney.wdpro.park.domain.interactors.e) this.validateGuestMapPermissionInteractorProvider.get(), (com.disney.wdpro.park.onetrust.e) this.oneTrustManagerProvider.get(), (com.disney.wdpro.dash.util.d) this.cbAuthStorageProvider.get(), this.badgeRefreshServiceProvider, (kotlinx.coroutines.l0) this.mainDispatcherProvider.get(), (com.disney.wdpro.park.contentsquare.l) this.screenReporterOAuthListenerProvider.get(), (MbleManager) this.managerProvider.get());
    }
}
