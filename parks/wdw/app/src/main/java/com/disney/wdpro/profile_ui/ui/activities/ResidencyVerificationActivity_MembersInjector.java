package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class ResidencyVerificationActivity_MembersInjector implements im0.b<ResidencyVerificationActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnviromnentProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private ResidencyVerificationActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<ProfileManager> jVar12, j<ProfileConfiguration> jVar13, j<com.disney.wdpro.commons.j> jVar14) {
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

    public static im0.b<ResidencyVerificationActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<ProfileManager> jVar12, j<ProfileConfiguration> jVar13, j<com.disney.wdpro.commons.j> jVar14) {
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
        com.disney.wdpro.commons.e.b(residencyVerificationActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(residencyVerificationActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(residencyVerificationActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(residencyVerificationActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(residencyVerificationActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(residencyVerificationActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(residencyVerificationActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        m.a(residencyVerificationActivity, (x) this.timeProvider.get());
        injectProfileManager(residencyVerificationActivity, (ProfileManager) this.profileManagerProvider.get());
        injectProfileConfiguration(residencyVerificationActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectCommonsEnviromnent(residencyVerificationActivity, (com.disney.wdpro.commons.j) this.commonsEnviromnentProvider.get());
    }
}
