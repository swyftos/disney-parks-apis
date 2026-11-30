package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentCheckoutFragment_MembersInjector implements sk0.b<PaymentCheckoutFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<PaymentViewModelFactory> viewModelFactoryProvider;

    private PaymentCheckoutFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PaymentViewModelFactory> jVar9) {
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

    public static sk0.b<PaymentCheckoutFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PaymentViewModelFactory> jVar9) {
        return new PaymentCheckoutFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectViewModelFactory(PaymentCheckoutFragment paymentCheckoutFragment, PaymentViewModelFactory paymentViewModelFactory) {
        paymentCheckoutFragment.viewModelFactory = paymentViewModelFactory;
    }

    public void injectMembers(PaymentCheckoutFragment paymentCheckoutFragment) {
        com.disney.wdpro.commons.g.d(paymentCheckoutFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(paymentCheckoutFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(paymentCheckoutFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(paymentCheckoutFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(paymentCheckoutFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(paymentCheckoutFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(paymentCheckoutFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(paymentCheckoutFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(paymentCheckoutFragment, (PaymentViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
