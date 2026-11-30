package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment_MembersInjector;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class PendingInvitationFragment_MembersInjector implements sk0.b<PendingInvitationFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<GuestConnectionMethodsFlutterRouting> guestConnectionMethodsFlutterRoutingProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private PendingInvitationFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<com.disney.wdpro.commons.x> jVar10, tk0.j<GuestConnectionMethodsFlutterRouting> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
        this.timeProvider = jVar10;
        this.guestConnectionMethodsFlutterRoutingProvider = jVar11;
    }

    public static sk0.b<PendingInvitationFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<com.disney.wdpro.commons.x> jVar10, tk0.j<GuestConnectionMethodsFlutterRouting> jVar11) {
        return new PendingInvitationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectGuestConnectionMethodsFlutterRouting(PendingInvitationFragment pendingInvitationFragment, GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        pendingInvitationFragment.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    public static void injectTime(PendingInvitationFragment pendingInvitationFragment, com.disney.wdpro.commons.x xVar) {
        pendingInvitationFragment.time = xVar;
    }

    public void injectMembers(PendingInvitationFragment pendingInvitationFragment) {
        com.disney.wdpro.commons.g.d(pendingInvitationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(pendingInvitationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(pendingInvitationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(pendingInvitationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(pendingInvitationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(pendingInvitationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(pendingInvitationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(pendingInvitationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseGuestDetailFragment_MembersInjector.injectFriendManager(pendingInvitationFragment, (FriendManager) this.friendManagerProvider.get());
        injectTime(pendingInvitationFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectGuestConnectionMethodsFlutterRouting(pendingInvitationFragment, (GuestConnectionMethodsFlutterRouting) this.guestConnectionMethodsFlutterRoutingProvider.get());
    }
}
