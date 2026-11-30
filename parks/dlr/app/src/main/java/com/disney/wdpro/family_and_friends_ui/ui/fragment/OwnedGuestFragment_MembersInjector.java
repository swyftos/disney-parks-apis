package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment_MembersInjector;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class OwnedGuestFragment_MembersInjector implements sk0.b<OwnedGuestFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<GuestConnectionMethodsFlutterRouting> guestConnectionMethodsFlutterRoutingProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<ProfileConfiguration> profileConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private OwnedGuestFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<ProfileConfiguration> jVar10, tk0.j<GuestConnectionMethodsFlutterRouting> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
        this.profileConfigurationProvider = jVar10;
        this.guestConnectionMethodsFlutterRoutingProvider = jVar11;
    }

    public static sk0.b<OwnedGuestFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<ProfileConfiguration> jVar10, tk0.j<GuestConnectionMethodsFlutterRouting> jVar11) {
        return new OwnedGuestFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectGuestConnectionMethodsFlutterRouting(OwnedGuestFragment ownedGuestFragment, GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        ownedGuestFragment.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    public static void injectProfileConfiguration(OwnedGuestFragment ownedGuestFragment, ProfileConfiguration profileConfiguration) {
        ownedGuestFragment.profileConfiguration = profileConfiguration;
    }

    public void injectMembers(OwnedGuestFragment ownedGuestFragment) {
        com.disney.wdpro.commons.g.d(ownedGuestFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(ownedGuestFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(ownedGuestFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(ownedGuestFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(ownedGuestFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(ownedGuestFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(ownedGuestFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(ownedGuestFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseGuestDetailFragment_MembersInjector.injectFriendManager(ownedGuestFragment, (FriendManager) this.friendManagerProvider.get());
        injectProfileConfiguration(ownedGuestFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectGuestConnectionMethodsFlutterRouting(ownedGuestFragment, (GuestConnectionMethodsFlutterRouting) this.guestConnectionMethodsFlutterRoutingProvider.get());
    }
}
