package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment_MembersInjector;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class OwnedGuestFragment_MembersInjector implements im0.b<OwnedGuestFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<FriendManager> friendManagerProvider;
    private final jm0.j<GuestConnectionMethodsFlutterRouting> guestConnectionMethodsFlutterRoutingProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ProfileConfiguration> profileConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private OwnedGuestFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<ProfileConfiguration> jVar10, jm0.j<GuestConnectionMethodsFlutterRouting> jVar11) {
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

    public static im0.b<OwnedGuestFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<ProfileConfiguration> jVar10, jm0.j<GuestConnectionMethodsFlutterRouting> jVar11) {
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
        com.disney.wdpro.commons.g.c(ownedGuestFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(ownedGuestFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(ownedGuestFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(ownedGuestFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(ownedGuestFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(ownedGuestFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseGuestDetailFragment_MembersInjector.injectFriendManager(ownedGuestFragment, (FriendManager) this.friendManagerProvider.get());
        injectProfileConfiguration(ownedGuestFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectGuestConnectionMethodsFlutterRouting(ownedGuestFragment, (GuestConnectionMethodsFlutterRouting) this.guestConnectionMethodsFlutterRoutingProvider.get());
    }
}
