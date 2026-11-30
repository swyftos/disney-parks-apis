package com.disney.wdpro.paymentsui.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class AddStoredValueActivity_MembersInjector implements sk0.b<AddStoredValueActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;
    private final j<PaymentViewModelFactory> viewModelFactoryProvider;

    private AddStoredValueActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<PaymentViewModelFactory> jVar13) {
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
        this.viewModelFactoryProvider = jVar13;
    }

    public static sk0.b<AddStoredValueActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<dagger.android.f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<PaymentViewModelFactory> jVar13) {
        return new AddStoredValueActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectViewModelFactory(AddStoredValueActivity addStoredValueActivity, PaymentViewModelFactory paymentViewModelFactory) {
        addStoredValueActivity.viewModelFactory = paymentViewModelFactory;
    }

    public void injectMembers(AddStoredValueActivity addStoredValueActivity) {
        com.disney.wdpro.commons.e.e(addStoredValueActivity, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.e.d(addStoredValueActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.e.g(addStoredValueActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.e.b(addStoredValueActivity, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.e.f(addStoredValueActivity, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.e.a(addStoredValueActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        com.disney.wdpro.commons.e.c(addStoredValueActivity, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.e.h(addStoredValueActivity, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.e.i(addStoredValueActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.e.j(addStoredValueActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.g.b(addStoredValueActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.g.a(addStoredValueActivity, (i0) this.navigationBarStrategyProvider.get());
        injectViewModelFactory(addStoredValueActivity, (PaymentViewModelFactory) this.viewModelFactoryProvider.get());
    }
}
