package com.disney.wdpro.paymentsui.activities;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class DpayOpenWalletActivity_MembersInjector implements im0.b<DpayOpenWalletActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<PaymentViewModelFactory> payViewModelFactoryProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private DpayOpenWalletActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<PaymentViewModelFactory> jVar13, j<u1.c> jVar14) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.payViewModelFactoryProvider = jVar13;
        this.viewModelFactoryProvider = jVar14;
    }

    public static im0.b<DpayOpenWalletActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<PaymentViewModelFactory> jVar13, j<u1.c> jVar14) {
        return new DpayOpenWalletActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectPayViewModelFactory(DpayOpenWalletActivity dpayOpenWalletActivity, PaymentViewModelFactory paymentViewModelFactory) {
        dpayOpenWalletActivity.payViewModelFactory = paymentViewModelFactory;
    }

    public static void injectViewModelFactory(DpayOpenWalletActivity dpayOpenWalletActivity, u1.c cVar) {
        dpayOpenWalletActivity.viewModelFactory = cVar;
    }

    public void injectMembers(DpayOpenWalletActivity dpayOpenWalletActivity) {
        com.disney.wdpro.commons.e.e(dpayOpenWalletActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(dpayOpenWalletActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(dpayOpenWalletActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(dpayOpenWalletActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(dpayOpenWalletActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(dpayOpenWalletActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(dpayOpenWalletActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(dpayOpenWalletActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(dpayOpenWalletActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(dpayOpenWalletActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(dpayOpenWalletActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(dpayOpenWalletActivity, (i0) this.navigationBarStrategyProvider.get());
        injectPayViewModelFactory(dpayOpenWalletActivity, (PaymentViewModelFactory) this.payViewModelFactoryProvider.get());
        injectViewModelFactory(dpayOpenWalletActivity, (u1.c) this.viewModelFactoryProvider.get());
    }
}
