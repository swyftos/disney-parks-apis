package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.analytics.AddAGuestAnalyticsHelper;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class QRAddGuestFragment_MembersInjector implements sk0.b<QRAddGuestFragment> {
    private final tk0.j<AddAGuestAnalyticsHelper> addAGuestAnalyticsHelperProvider;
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

    private QRAddGuestFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<AddAGuestAnalyticsHelper> jVar10, tk0.j<f50.c> jVar11) {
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

    public static sk0.b<QRAddGuestFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<AddAGuestAnalyticsHelper> jVar10, tk0.j<f50.c> jVar11) {
        return new QRAddGuestFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAddAGuestAnalyticsHelper(QRAddGuestFragment qRAddGuestFragment, AddAGuestAnalyticsHelper addAGuestAnalyticsHelper) {
        qRAddGuestFragment.addAGuestAnalyticsHelper = addAGuestAnalyticsHelper;
    }

    public static void injectFriendManager(QRAddGuestFragment qRAddGuestFragment, FriendManager friendManager) {
        qRAddGuestFragment.friendManager = friendManager;
    }

    public static void injectViewModelFactory(QRAddGuestFragment qRAddGuestFragment, f50.c cVar) {
        qRAddGuestFragment.viewModelFactory = cVar;
    }

    public void injectMembers(QRAddGuestFragment qRAddGuestFragment) {
        com.disney.wdpro.commons.g.d(qRAddGuestFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(qRAddGuestFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(qRAddGuestFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(qRAddGuestFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(qRAddGuestFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(qRAddGuestFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(qRAddGuestFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(qRAddGuestFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectFriendManager(qRAddGuestFragment, (FriendManager) this.friendManagerProvider.get());
        injectAddAGuestAnalyticsHelper(qRAddGuestFragment, (AddAGuestAnalyticsHelper) this.addAGuestAnalyticsHelperProvider.get());
        injectViewModelFactory(qRAddGuestFragment, (f50.c) this.viewModelFactoryProvider.get());
    }
}
