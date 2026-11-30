package com.disney.hkdlprofile.login.views;

import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class SignInActivity_MembersInjector implements bl0.b<SignInActivity> {
    private final dl0.j<ko.a> adobeNotificationTrackingHelperProvider;
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<StickyEventBus> busProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final dl0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final dl0.j<zo.c> screenReporterLifecycleObserverProvider;
    private final dl0.j<Optional<zo.b>> screenReporterProvider;
    private final dl0.j<SecretConfig> secretConfigProvider;

    private SignInActivity_MembersInjector(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<qm.n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<LightBoxSessionManager> jVar11) {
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

    public static bl0.b<SignInActivity> create(dl0.j<StickyEventBus> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.aligator.c.b> jVar3, dl0.j<qm.j> jVar4, dl0.j<qm.n> jVar5, dl0.j<ko.a> jVar6, dl0.j<cl0.f<Object>> jVar7, dl0.j<Optional<zo.b>> jVar8, dl0.j<zo.c> jVar9, dl0.j<SecretConfig> jVar10, dl0.j<LightBoxSessionManager> jVar11) {
        return new SignInActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectLightBoxSessionManager(SignInActivity signInActivity, LightBoxSessionManager lightBoxSessionManager) {
        signInActivity.lightBoxSessionManager = lightBoxSessionManager;
    }

    public void injectMembers(SignInActivity signInActivity) {
        com.disney.wdpro.commons.e.e(signInActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(signInActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(signInActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(signInActivity, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(signInActivity, (qm.n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(signInActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(signInActivity, (cl0.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(signInActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(signInActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(signInActivity, (SecretConfig) this.secretConfigProvider.get());
        injectLightBoxSessionManager(signInActivity, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
    }
}
