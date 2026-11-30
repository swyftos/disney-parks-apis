package com.disney.wdpro.family_and_friends_ui.profile.activity;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity_MembersInjector;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class ProfileTabViewActivity_MembersInjector implements im0.b<ProfileTabViewActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FnfEmbedIntentProvider> flutterIntentProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private ProfileTabViewActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ProfileConfiguration> jVar13, j<FnfEmbedIntentProvider> jVar14) {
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
        this.flutterIntentProvider = jVar14;
    }

    public static im0.b<ProfileTabViewActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<ProfileConfiguration> jVar13, j<FnfEmbedIntentProvider> jVar14) {
        return new ProfileTabViewActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectFlutterIntentProvider(ProfileTabViewActivity profileTabViewActivity, FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        profileTabViewActivity.flutterIntentProvider = fnfEmbedIntentProvider;
    }

    public void injectMembers(ProfileTabViewActivity profileTabViewActivity) {
        e.e(profileTabViewActivity, (StickyEventBus) this.busProvider.get());
        e.d(profileTabViewActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(profileTabViewActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(profileTabViewActivity, (k) this.analyticsHelperProvider.get());
        e.f(profileTabViewActivity, (o) this.crashHelperProvider.get());
        e.a(profileTabViewActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(profileTabViewActivity, (f) this.androidInjectorProvider.get());
        e.h(profileTabViewActivity, (Optional) this.screenReporterProvider.get());
        e.i(profileTabViewActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(profileTabViewActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(profileTabViewActivity, (x) this.timeProvider.get());
        g.a(profileTabViewActivity, (i0) this.navigationBarStrategyProvider.get());
        ProfileViewActivity_MembersInjector.injectProfileConfiguration(profileTabViewActivity, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectFlutterIntentProvider(profileTabViewActivity, (FnfEmbedIntentProvider) this.flutterIntentProvider.get());
    }
}
