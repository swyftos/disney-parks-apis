package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.analytics.FriendLandingAnalyticsHelper;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendLandingFragment_MembersInjector implements sk0.b<FriendLandingFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendEnvironment> friendEnvProvider;
    private final tk0.j<FriendLandingAnalyticsHelper> friendLandingAnalyticsHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<GuestConnectionMethodsFlutterRouting> guestConnectionMethodsFlutterRoutingProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<ProfileConfiguration> profileConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private FriendLandingFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<FriendLandingAnalyticsHelper> jVar10, tk0.j<ProfileConfiguration> jVar11, tk0.j<FriendEnvironment> jVar12, tk0.j<GuestConnectionMethodsFlutterRouting> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
        this.friendLandingAnalyticsHelperProvider = jVar10;
        this.profileConfigurationProvider = jVar11;
        this.friendEnvProvider = jVar12;
        this.guestConnectionMethodsFlutterRoutingProvider = jVar13;
    }

    public static sk0.b<FriendLandingFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<FriendLandingAnalyticsHelper> jVar10, tk0.j<ProfileConfiguration> jVar11, tk0.j<FriendEnvironment> jVar12, tk0.j<GuestConnectionMethodsFlutterRouting> jVar13) {
        return new FriendLandingFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectFriendEnv(FriendLandingFragment friendLandingFragment, FriendEnvironment friendEnvironment) {
        friendLandingFragment.friendEnv = friendEnvironment;
    }

    public static void injectFriendLandingAnalyticsHelper(FriendLandingFragment friendLandingFragment, FriendLandingAnalyticsHelper friendLandingAnalyticsHelper) {
        friendLandingFragment.friendLandingAnalyticsHelper = friendLandingAnalyticsHelper;
    }

    public static void injectFriendManager(FriendLandingFragment friendLandingFragment, FriendManager friendManager) {
        friendLandingFragment.friendManager = friendManager;
    }

    public static void injectGuestConnectionMethodsFlutterRouting(FriendLandingFragment friendLandingFragment, GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        friendLandingFragment.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    public static void injectProfileConfiguration(FriendLandingFragment friendLandingFragment, ProfileConfiguration profileConfiguration) {
        friendLandingFragment.profileConfiguration = profileConfiguration;
    }

    public void injectMembers(FriendLandingFragment friendLandingFragment) {
        com.disney.wdpro.commons.g.d(friendLandingFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(friendLandingFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(friendLandingFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(friendLandingFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(friendLandingFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(friendLandingFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(friendLandingFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(friendLandingFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectFriendManager(friendLandingFragment, (FriendManager) this.friendManagerProvider.get());
        injectFriendLandingAnalyticsHelper(friendLandingFragment, (FriendLandingAnalyticsHelper) this.friendLandingAnalyticsHelperProvider.get());
        injectProfileConfiguration(friendLandingFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectFriendEnv(friendLandingFragment, (FriendEnvironment) this.friendEnvProvider.get());
        injectGuestConnectionMethodsFlutterRouting(friendLandingFragment, (GuestConnectionMethodsFlutterRouting) this.guestConnectionMethodsFlutterRoutingProvider.get());
    }
}
