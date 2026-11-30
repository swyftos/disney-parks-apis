package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ResidencyVerificationActivity_MembersInjector implements bl0.b<ResidencyVerificationActivity> {
    private final j<ko.a> adobeNotificationTrackingHelperProvider;
    private final j<qm.j> analyticsHelperProvider;
    private final j<cl0.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnviromnentProvider;
    private final j<n> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<SecretConfig> secretConfigProvider;
    private final j<x> timeProvider;

    private ResidencyVerificationActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<cl0.f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<ProfileManager> jVar12, j<ProfileConfiguration> jVar13, j<com.disney.wdpro.commons.j> jVar14) {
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
        this.timeProvider = jVar11;
        this.profileManagerProvider = jVar12;
        this.profileConfigurationProvider = jVar13;
        this.commonsEnviromnentProvider = jVar14;
    }

    public static bl0.b<ResidencyVerificationActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<cl0.f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<ProfileManager> jVar12, j<ProfileConfiguration> jVar13, j<com.disney.wdpro.commons.j> jVar14) {
        return new ResidencyVerificationActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectCommonsEnviromnent(ResidencyVerificationActivity residencyVerificationActivity, com.disney.wdpro.commons.j jVar) {
        residencyVerificationActivity.commonsEnviromnent = jVar;
    }

    public static void injectProfileConfiguration(ResidencyVerificationActivity residencyVerificationActivity, ProfileConfiguration profileConfiguration) {
        residencyVerificationActivity.profileConfiguration = profileConfiguration;
    }

    public static void injectProfileManager(ResidencyVerificationActivity residencyVerificationActivity, ProfileManager profileManager) {
        residencyVerificationActivity.profileManager = profileManager;
    }

    public void injectMembers(ResidencyVerificationActivity residencyVerificationActivity) {
        com.disney.wdpro.commons.e.e(residencyVerificationActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(residencyVerificationActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(residencyVerificationActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(residencyVerificationActivity, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(residencyVerificationActivity, (n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(residencyVerificationActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(residencyVerificationActivity, (cl0.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(residencyVerificationActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(residencyVerificationActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(residencyVerificationActivity, (SecretConfig) this.secretConfigProvider.get());
        m.a(residencyVerificationActivity, (x) this.timeProvider.get());
        injectProfileManager(residencyVerificationActivity, (ProfileManager) this.profileManagerProvider.get());
        injectProfileConfiguration(residencyVerificationActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectCommonsEnviromnent(residencyVerificationActivity, (com.disney.wdpro.commons.j) this.commonsEnviromnentProvider.get());
    }
}
