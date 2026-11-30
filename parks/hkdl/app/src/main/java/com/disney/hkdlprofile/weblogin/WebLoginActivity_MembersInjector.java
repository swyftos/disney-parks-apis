package com.disney.hkdlprofile.weblogin;

import cl0.f;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class WebLoginActivity_MembersInjector implements bl0.b<WebLoginActivity> {
    private final j<ko.a> adobeNotificationTrackingHelperProvider;
    private final j<qm.j> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<SecretConfig> secretConfigProvider;

    private WebLoginActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<LightBoxSessionManager> jVar11) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.lightBoxSessionManagerProvider = jVar11;
    }

    public static bl0.b<WebLoginActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<LightBoxSessionManager> jVar11) {
        return new WebLoginActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectLightBoxSessionManager(WebLoginActivity webLoginActivity, LightBoxSessionManager lightBoxSessionManager) {
        webLoginActivity.lightBoxSessionManager = lightBoxSessionManager;
    }

    public void injectMembers(WebLoginActivity webLoginActivity) {
        com.disney.wdpro.commons.e.e(webLoginActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(webLoginActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(webLoginActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(webLoginActivity, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(webLoginActivity, (n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(webLoginActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(webLoginActivity, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(webLoginActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(webLoginActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(webLoginActivity, (SecretConfig) this.secretConfigProvider.get());
        injectLightBoxSessionManager(webLoginActivity, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
    }
}
