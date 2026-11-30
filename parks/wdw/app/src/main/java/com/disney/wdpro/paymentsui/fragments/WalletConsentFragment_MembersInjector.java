package com.disney.wdpro.paymentsui.fragments;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class WalletConsentFragment_MembersInjector implements im0.b<WalletConsentFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<PaymentViewModelFactory> viewModelFactoryProvider;

    private WalletConsentFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PaymentViewModelFactory> jVar9) {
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

    public static im0.b<WalletConsentFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<PaymentViewModelFactory> jVar9) {
        return new WalletConsentFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectViewModelFactory(WalletConsentFragment walletConsentFragment, PaymentViewModelFactory paymentViewModelFactory) {
        walletConsentFragment.viewModelFactory = paymentViewModelFactory;
    }

    public void injectMembers(WalletConsentFragment walletConsentFragment) {
        com.disney.wdpro.commons.g.d(walletConsentFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(walletConsentFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(walletConsentFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(walletConsentFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(walletConsentFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(walletConsentFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(walletConsentFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(walletConsentFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectViewModelFactory(walletConsentFragment, (PaymentViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
