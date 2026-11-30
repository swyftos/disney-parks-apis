package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class QRDuplicatedGuestFragment_MembersInjector implements im0.b<QRDuplicatedGuestFragment> {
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

    private QRDuplicatedGuestFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<s50.j> jVar10) {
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

    public static im0.b<QRDuplicatedGuestFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<s50.j> jVar10) {
        return new QRDuplicatedGuestFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectViewModelFactory(QRDuplicatedGuestFragment qRDuplicatedGuestFragment, s50.j jVar) {
        qRDuplicatedGuestFragment.viewModelFactory = jVar;
    }

    public void injectMembers(QRDuplicatedGuestFragment qRDuplicatedGuestFragment) {
        com.disney.wdpro.commons.g.d(qRDuplicatedGuestFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(qRDuplicatedGuestFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(qRDuplicatedGuestFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(qRDuplicatedGuestFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(qRDuplicatedGuestFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(qRDuplicatedGuestFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(qRDuplicatedGuestFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(qRDuplicatedGuestFragment, (dagger.android.f) this.androidInjectorProvider.get());
        DuplicatedGuestFragment_MembersInjector.injectFriendManager(qRDuplicatedGuestFragment, (FriendManager) this.friendManagerProvider.get());
        injectViewModelFactory(qRDuplicatedGuestFragment, (s50.j) this.viewModelFactoryProvider.get());
    }
}
