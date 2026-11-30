package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class AddEditAddressCompactFragment_MembersInjector implements sk0.b<AddEditAddressCompactFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PaymentViewModelFactory> payViewModelFactoryProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private AddEditAddressCompactFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PaymentViewModelFactory> jVar9, tk0.j<androidx.lifecycle.u1.c> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.payViewModelFactoryProvider = jVar9;
        this.viewModelFactoryProvider = jVar10;
    }

    public static sk0.b<AddEditAddressCompactFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<PaymentViewModelFactory> jVar9, tk0.j<androidx.lifecycle.u1.c> jVar10) {
        return new AddEditAddressCompactFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectPayViewModelFactory(AddEditAddressCompactFragment addEditAddressCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditAddressCompactFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditAddressCompactFragment addEditAddressCompactFragment, androidx.lifecycle.u1.c cVar) {
        addEditAddressCompactFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AddEditAddressCompactFragment addEditAddressCompactFragment) {
        com.disney.wdpro.commons.g.d(addEditAddressCompactFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(addEditAddressCompactFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(addEditAddressCompactFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(addEditAddressCompactFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(addEditAddressCompactFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(addEditAddressCompactFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(addEditAddressCompactFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(addEditAddressCompactFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectPayViewModelFactory(addEditAddressCompactFragment, (PaymentViewModelFactory) this.payViewModelFactoryProvider.get());
        injectViewModelFactory(addEditAddressCompactFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
