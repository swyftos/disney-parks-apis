package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendAvatarTaxonomySelectorFragment_MembersInjector implements sk0.b<FriendAvatarTaxonomySelectorFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private FriendAvatarTaxonomySelectorFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
    }

    public static sk0.b<FriendAvatarTaxonomySelectorFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9) {
        return new FriendAvatarTaxonomySelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectFriendManager(FriendAvatarTaxonomySelectorFragment friendAvatarTaxonomySelectorFragment, FriendManager friendManager) {
        friendAvatarTaxonomySelectorFragment.friendManager = friendManager;
    }

    public void injectMembers(FriendAvatarTaxonomySelectorFragment friendAvatarTaxonomySelectorFragment) {
        com.disney.wdpro.commons.g.d(friendAvatarTaxonomySelectorFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(friendAvatarTaxonomySelectorFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(friendAvatarTaxonomySelectorFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(friendAvatarTaxonomySelectorFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(friendAvatarTaxonomySelectorFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(friendAvatarTaxonomySelectorFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(friendAvatarTaxonomySelectorFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(friendAvatarTaxonomySelectorFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectFriendManager(friendAvatarTaxonomySelectorFragment, (FriendManager) this.friendManagerProvider.get());
    }
}
