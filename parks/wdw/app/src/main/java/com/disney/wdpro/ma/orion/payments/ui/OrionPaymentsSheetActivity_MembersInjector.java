package com.disney.wdpro.ma.orion.payments.ui;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes11.dex */
public final class OrionPaymentsSheetActivity_MembersInjector implements im0.b<OrionPaymentsSheetActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<MAViewModelFactory<OrionPaymentBtnFeedViewModel>> paymentBtnViewModelFactoryProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    private OrionPaymentsSheetActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionPaymentBtnFeedViewModel>> jVar11) {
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
        this.paymentBtnViewModelFactoryProvider = jVar11;
    }

    public static im0.b<OrionPaymentsSheetActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionPaymentBtnFeedViewModel>> jVar11) {
        return new OrionPaymentsSheetActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectPaymentBtnViewModelFactory(OrionPaymentsSheetActivity orionPaymentsSheetActivity, MAViewModelFactory<OrionPaymentBtnFeedViewModel> mAViewModelFactory) {
        orionPaymentsSheetActivity.paymentBtnViewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPaymentsSheetActivity orionPaymentsSheetActivity) {
        e.e(orionPaymentsSheetActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionPaymentsSheetActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionPaymentsSheetActivity, (c.b) this.navigationListenerProvider.get());
        e.b(orionPaymentsSheetActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionPaymentsSheetActivity, (o) this.crashHelperProvider.get());
        e.a(orionPaymentsSheetActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionPaymentsSheetActivity, (f) this.androidInjectorProvider.get());
        e.h(orionPaymentsSheetActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionPaymentsSheetActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionPaymentsSheetActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectPaymentBtnViewModelFactory(orionPaymentsSheetActivity, (MAViewModelFactory) this.paymentBtnViewModelFactoryProvider.get());
    }
}
