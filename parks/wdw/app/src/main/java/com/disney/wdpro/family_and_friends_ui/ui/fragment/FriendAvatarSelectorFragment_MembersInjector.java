package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendAvatarSelectorFragment_MembersInjector implements im0.b<FriendAvatarSelectorFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<AvatarSorter> avatarSorterProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<FriendManager> friendManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private FriendAvatarSelectorFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<AvatarSorter> jVar9, jm0.j<com.disney.wdpro.commons.monitor.v> jVar10, jm0.j<FriendManager> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.avatarSorterProvider = jVar9;
        this.reachabilityMonitorProvider = jVar10;
        this.friendManagerProvider = jVar11;
    }

    public static im0.b<FriendAvatarSelectorFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<AvatarSorter> jVar9, jm0.j<com.disney.wdpro.commons.monitor.v> jVar10, jm0.j<FriendManager> jVar11) {
        return new FriendAvatarSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectFriendManager(FriendAvatarSelectorFragment friendAvatarSelectorFragment, FriendManager friendManager) {
        friendAvatarSelectorFragment.friendManager = friendManager;
    }

    public void injectMembers(FriendAvatarSelectorFragment friendAvatarSelectorFragment) {
        com.disney.wdpro.commons.g.d(friendAvatarSelectorFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(friendAvatarSelectorFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(friendAvatarSelectorFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(friendAvatarSelectorFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(friendAvatarSelectorFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(friendAvatarSelectorFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(friendAvatarSelectorFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(friendAvatarSelectorFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseAvatarSelectorFragment_MembersInjector.injectAvatarSorter(friendAvatarSelectorFragment, (AvatarSorter) this.avatarSorterProvider.get());
        BaseAvatarSelectorFragment_MembersInjector.injectReachabilityMonitor(friendAvatarSelectorFragment, (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get());
        injectFriendManager(friendAvatarSelectorFragment, (FriendManager) this.friendManagerProvider.get());
    }
}
