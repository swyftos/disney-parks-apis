package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.ui.fragments.BaseAvatarSelectorFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendAvatarSelectorFragment_MembersInjector implements sk0.b<FriendAvatarSelectorFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<AvatarSorter> avatarSorterProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private FriendAvatarSelectorFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<AvatarSorter> jVar9, tk0.j<com.disney.wdpro.commons.monitor.v> jVar10, tk0.j<FriendManager> jVar11) {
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

    public static sk0.b<FriendAvatarSelectorFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<AvatarSorter> jVar9, tk0.j<com.disney.wdpro.commons.monitor.v> jVar10, tk0.j<FriendManager> jVar11) {
        return new FriendAvatarSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectFriendManager(FriendAvatarSelectorFragment friendAvatarSelectorFragment, FriendManager friendManager) {
        friendAvatarSelectorFragment.friendManager = friendManager;
    }

    public void injectMembers(FriendAvatarSelectorFragment friendAvatarSelectorFragment) {
        com.disney.wdpro.commons.g.d(friendAvatarSelectorFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(friendAvatarSelectorFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(friendAvatarSelectorFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(friendAvatarSelectorFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(friendAvatarSelectorFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(friendAvatarSelectorFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(friendAvatarSelectorFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(friendAvatarSelectorFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseAvatarSelectorFragment_MembersInjector.injectAvatarSorter(friendAvatarSelectorFragment, (AvatarSorter) this.avatarSorterProvider.get());
        BaseAvatarSelectorFragment_MembersInjector.injectReachabilityMonitor(friendAvatarSelectorFragment, (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get());
        injectFriendManager(friendAvatarSelectorFragment, (FriendManager) this.friendManagerProvider.get());
    }
}
