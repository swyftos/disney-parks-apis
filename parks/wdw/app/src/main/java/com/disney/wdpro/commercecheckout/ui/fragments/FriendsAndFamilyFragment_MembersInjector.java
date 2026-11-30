package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.ui.FriendsAndFamilyManager;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.FriendsAndFamilyPresenter;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public final class FriendsAndFamilyFragment_MembersInjector implements im0.b<FriendsAndFamilyFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<FriendsAndFamilyManager> friendsAndFamilyManagerProvider;
    private final jm0.j<FriendsAndFamilyPresenter> friendsAndFamilyPresenterProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private FriendsAndFamilyFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<FriendsAndFamilyPresenter> jVar10, jm0.j<FriendsAndFamilyManager> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.checkoutResourceManagerProvider = jVar9;
        this.friendsAndFamilyPresenterProvider = jVar10;
        this.friendsAndFamilyManagerProvider = jVar11;
    }

    public static im0.b<FriendsAndFamilyFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<FriendsAndFamilyPresenter> jVar10, jm0.j<FriendsAndFamilyManager> jVar11) {
        return new FriendsAndFamilyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectFriendsAndFamilyManager(FriendsAndFamilyFragment friendsAndFamilyFragment, FriendsAndFamilyManager friendsAndFamilyManager) {
        friendsAndFamilyFragment.friendsAndFamilyManager = friendsAndFamilyManager;
    }

    public static void injectFriendsAndFamilyPresenter(FriendsAndFamilyFragment friendsAndFamilyFragment, FriendsAndFamilyPresenter friendsAndFamilyPresenter) {
        friendsAndFamilyFragment.friendsAndFamilyPresenter = friendsAndFamilyPresenter;
    }

    public void injectMembers(FriendsAndFamilyFragment friendsAndFamilyFragment) {
        com.disney.wdpro.commons.g.d(friendsAndFamilyFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(friendsAndFamilyFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(friendsAndFamilyFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(friendsAndFamilyFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(friendsAndFamilyFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(friendsAndFamilyFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(friendsAndFamilyFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(friendsAndFamilyFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(friendsAndFamilyFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectFriendsAndFamilyPresenter(friendsAndFamilyFragment, (FriendsAndFamilyPresenter) this.friendsAndFamilyPresenterProvider.get());
        injectFriendsAndFamilyManager(friendsAndFamilyFragment, (FriendsAndFamilyManager) this.friendsAndFamilyManagerProvider.get());
    }
}
