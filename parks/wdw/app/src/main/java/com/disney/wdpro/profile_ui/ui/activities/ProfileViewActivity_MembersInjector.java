package com.disney.wdpro.profile_ui.ui.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class ProfileViewActivity_MembersInjector implements im0.b<ProfileViewActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private ProfileViewActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ProfileConfiguration> jVar13) {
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

    public static im0.b<ProfileViewActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ProfileConfiguration> jVar13) {
        return new ProfileViewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectProfileConfiguration(ProfileViewActivity profileViewActivity, ProfileConfiguration profileConfiguration) {
        profileViewActivity.profileConfiguration = profileConfiguration;
    }

    public void injectMembers(ProfileViewActivity profileViewActivity) {
        com.disney.wdpro.commons.e.e(profileViewActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(profileViewActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(profileViewActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(profileViewActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(profileViewActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(profileViewActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(profileViewActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(profileViewActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(profileViewActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(profileViewActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(profileViewActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(profileViewActivity, (i0) this.navigationBarStrategyProvider.get());
        injectProfileConfiguration(profileViewActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
