package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class QRGuestConfirmationFragment_MembersInjector implements sk0.b<QRGuestConfirmationFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<f50.c> viewModelFactoryProvider;

    private QRGuestConfirmationFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<f50.c> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
    }

    public static sk0.b<QRGuestConfirmationFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<f50.c> jVar9) {
        return new QRGuestConfirmationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectViewModelFactory(QRGuestConfirmationFragment qRGuestConfirmationFragment, f50.c cVar) {
        qRGuestConfirmationFragment.viewModelFactory = cVar;
    }

    public void injectMembers(QRGuestConfirmationFragment qRGuestConfirmationFragment) {
        com.disney.wdpro.commons.g.d(qRGuestConfirmationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(qRGuestConfirmationFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(qRGuestConfirmationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(qRGuestConfirmationFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(qRGuestConfirmationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(qRGuestConfirmationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(qRGuestConfirmationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(qRGuestConfirmationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(qRGuestConfirmationFragment, (f50.c) this.viewModelFactoryProvider.get());
    }
}
