package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class AddEditSVCardCompactFragment_MembersInjector implements im0.b<AddEditSVCardCompactFragment> {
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

    private AddEditSVCardCompactFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PaymentViewModelFactory> jVar9, jm0.j<androidx.lifecycle.u1.c> jVar10) {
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

    public static im0.b<AddEditSVCardCompactFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PaymentViewModelFactory> jVar9, jm0.j<androidx.lifecycle.u1.c> jVar10) {
        return new AddEditSVCardCompactFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectPayViewModelFactory(AddEditSVCardCompactFragment addEditSVCardCompactFragment, PaymentViewModelFactory paymentViewModelFactory) {
        addEditSVCardCompactFragment.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(AddEditSVCardCompactFragment addEditSVCardCompactFragment, androidx.lifecycle.u1.c cVar) {
        addEditSVCardCompactFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AddEditSVCardCompactFragment addEditSVCardCompactFragment) {
        com.disney.wdpro.commons.g.d(addEditSVCardCompactFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(addEditSVCardCompactFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(addEditSVCardCompactFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(addEditSVCardCompactFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(addEditSVCardCompactFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(addEditSVCardCompactFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(addEditSVCardCompactFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(addEditSVCardCompactFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectPayViewModelFactory(addEditSVCardCompactFragment, (PaymentViewModelFactory) this.payViewModelFactoryProvider.get());
        injectViewModelFactory(addEditSVCardCompactFragment, (androidx.lifecycle.u1.c) this.viewModelFactoryProvider.get());
    }
}
