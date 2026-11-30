package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import dl0.j;
import java.util.Optional;
import ln0.i0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileViewActivity_MembersInjector implements bl0.b<ProfileViewActivity> {
    private final j<ko.a> adobeNotificationTrackingHelperProvider;
    private final j<qm.j> analyticsHelperProvider;
    private final j<cl0.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<n> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<zo.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<zo.b>> screenReporterProvider;
    private final j<SecretConfig> secretConfigProvider;
    private final j<x> timeProvider;

    private ProfileViewActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<cl0.f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<ProfileConfiguration> jVar13) {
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
        this.navigationBarStrategyProvider = jVar12;
        this.profileConfigurationProvider = jVar13;
    }

    public static bl0.b<ProfileViewActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<qm.j> jVar4, j<n> jVar5, j<ko.a> jVar6, j<cl0.f<Object>> jVar7, j<Optional<zo.b>> jVar8, j<zo.c> jVar9, j<SecretConfig> jVar10, j<x> jVar11, j<i0> jVar12, j<ProfileConfiguration> jVar13) {
        return new ProfileViewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectProfileConfiguration(ProfileViewActivity profileViewActivity, ProfileConfiguration profileConfiguration) {
        profileViewActivity.profileConfiguration = profileConfiguration;
    }

    public void injectMembers(ProfileViewActivity profileViewActivity) {
        com.disney.wdpro.commons.e.e(profileViewActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(profileViewActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(profileViewActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(profileViewActivity, (qm.j) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(profileViewActivity, (n) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(profileViewActivity, (ko.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(profileViewActivity, (cl0.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(profileViewActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(profileViewActivity, (zo.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(profileViewActivity, (SecretConfig) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(profileViewActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(profileViewActivity, (i0) this.navigationBarStrategyProvider.get());
        injectProfileConfiguration(profileViewActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
