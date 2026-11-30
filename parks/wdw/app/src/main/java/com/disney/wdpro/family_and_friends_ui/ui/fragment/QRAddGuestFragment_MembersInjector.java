package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.analytics.AddAGuestAnalyticsHelper;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class QRAddGuestFragment_MembersInjector implements im0.b<QRAddGuestFragment> {
    private final jm0.j<AddAGuestAnalyticsHelper> addAGuestAnalyticsHelperProvider;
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

    private QRAddGuestFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<AddAGuestAnalyticsHelper> jVar10, jm0.j<s50.j> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
        this.addAGuestAnalyticsHelperProvider = jVar10;
        this.viewModelFactoryProvider = jVar11;
    }

    public static im0.b<QRAddGuestFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<AddAGuestAnalyticsHelper> jVar10, jm0.j<s50.j> jVar11) {
        return new QRAddGuestFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAddAGuestAnalyticsHelper(QRAddGuestFragment qRAddGuestFragment, AddAGuestAnalyticsHelper addAGuestAnalyticsHelper) {
        qRAddGuestFragment.addAGuestAnalyticsHelper = addAGuestAnalyticsHelper;
    }

    public static void injectFriendManager(QRAddGuestFragment qRAddGuestFragment, FriendManager friendManager) {
        qRAddGuestFragment.friendManager = friendManager;
    }

    public static void injectViewModelFactory(QRAddGuestFragment qRAddGuestFragment, s50.j jVar) {
        qRAddGuestFragment.viewModelFactory = jVar;
    }

    public void injectMembers(QRAddGuestFragment qRAddGuestFragment) {
        com.disney.wdpro.commons.g.d(qRAddGuestFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(qRAddGuestFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(qRAddGuestFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(qRAddGuestFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(qRAddGuestFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(qRAddGuestFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(qRAddGuestFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(qRAddGuestFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectFriendManager(qRAddGuestFragment, (FriendManager) this.friendManagerProvider.get());
        injectAddAGuestAnalyticsHelper(qRAddGuestFragment, (AddAGuestAnalyticsHelper) this.addAGuestAnalyticsHelperProvider.get());
        injectViewModelFactory(qRAddGuestFragment, (s50.j) this.viewModelFactoryProvider.get());
    }
}
