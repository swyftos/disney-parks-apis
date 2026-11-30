package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class QRFindMatchFragment_MembersInjector implements im0.b<QRFindMatchFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<FriendManager> friendManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<s50.j> viewModelFactoryProvider;

    private QRFindMatchFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<s50.j> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
        this.viewModelFactoryProvider = jVar10;
    }

    public static im0.b<QRFindMatchFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<s50.j> jVar10) {
        return new QRFindMatchFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectFriendManager(QRFindMatchFragment qRFindMatchFragment, FriendManager friendManager) {
        qRFindMatchFragment.friendManager = friendManager;
    }

    public static void injectViewModelFactory(QRFindMatchFragment qRFindMatchFragment, s50.j jVar) {
        qRFindMatchFragment.viewModelFactory = jVar;
    }

    public void injectMembers(QRFindMatchFragment qRFindMatchFragment) {
        com.disney.wdpro.commons.g.d(qRFindMatchFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(qRFindMatchFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(qRFindMatchFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(qRFindMatchFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(qRFindMatchFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(qRFindMatchFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(qRFindMatchFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(qRFindMatchFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectFriendManager(qRFindMatchFragment, (FriendManager) this.friendManagerProvider.get());
        injectViewModelFactory(qRFindMatchFragment, (s50.j) this.viewModelFactoryProvider.get());
    }
}
