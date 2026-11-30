package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class AddEditCreditCardFragment_MembersInjector implements im0.b<AddEditCreditCardFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PaymentViewModelFactory> payViewModelFactoryProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<androidx.lifecycle.u1.c> viewModelFactoryProvider;

    private AddEditCreditCardFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PaymentViewModelFactory> jVar9, jm0.j<androidx.lifecycle.u1.c> jVar10) {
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

    public static im0.b<AddEditCreditCardFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PaymentViewModelFactory> jVar9, jm0.j<androidx.lifecycle.u1.c> jVar10) {
        return new AddEditCreditCardFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectPayViewModelFactory(AddEditCreditCardFragment addEditCreditCardFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditCreditCardFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditCreditCardFragment addEditCreditCardFragment, androidx.lifecycle.u1.c cVar) {
        addEditCreditCardFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AddEditCreditCardFragment addEditCreditCardFragment) {
        com.disney.wdpro.commons.g.d(addEditCreditCardFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(addEditCreditCardFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(addEditCreditCardFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(addEditCreditCardFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(addEditCreditCardFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(addEditCreditCardFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(addEditCreditCardFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(addEditCreditCardFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectPayViewModelFactory(addEditCreditCardFragment, (PaymentViewModelFactory) this.payViewModelFactoryProvider.get());
        injectViewModelFactory(addEditCreditCardFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
