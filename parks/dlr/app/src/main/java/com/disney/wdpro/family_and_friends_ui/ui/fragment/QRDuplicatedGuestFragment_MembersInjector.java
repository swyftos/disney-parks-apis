package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class QRDuplicatedGuestFragment_MembersInjector implements sk0.b<QRDuplicatedGuestFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<f50.c> viewModelFactoryProvider;

    private QRDuplicatedGuestFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<f50.c> jVar10) {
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

    public static sk0.b<QRDuplicatedGuestFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<f50.c> jVar10) {
        return new QRDuplicatedGuestFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectViewModelFactory(QRDuplicatedGuestFragment qRDuplicatedGuestFragment, f50.c cVar) {
        qRDuplicatedGuestFragment.viewModelFactory = cVar;
    }

    public void injectMembers(QRDuplicatedGuestFragment qRDuplicatedGuestFragment) {
        com.disney.wdpro.commons.g.d(qRDuplicatedGuestFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(qRDuplicatedGuestFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(qRDuplicatedGuestFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(qRDuplicatedGuestFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(qRDuplicatedGuestFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(qRDuplicatedGuestFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(qRDuplicatedGuestFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(qRDuplicatedGuestFragment, (dagger.android.f) this.androidInjectorProvider.get());
        DuplicatedGuestFragment_MembersInjector.injectFriendManager(qRDuplicatedGuestFragment, (FriendManager) this.friendManagerProvider.get());
        injectViewModelFactory(qRDuplicatedGuestFragment, (f50.c) this.viewModelFactoryProvider.get());
    }
}
