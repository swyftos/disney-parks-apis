package com.disney.wdpro.ma.orion.pam.payments.ui;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamPaymentsSheetActivity_MembersInjector implements im0.b<OrionPamPaymentsSheetActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<OrionPamNewRelicReporter> newRelicReporterProvider;
    private final j<MAViewModelFactory<OrionPamPaymentBtnFeedViewModel>> paymentBtnViewModelFactoryProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    private OrionPamPaymentsSheetActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionPamPaymentBtnFeedViewModel>> jVar11, j<OrionPamNewRelicReporter> jVar12) {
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
        this.newRelicReporterProvider = jVar12;
    }

    public static im0.b<OrionPamPaymentsSheetActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionPamPaymentBtnFeedViewModel>> jVar11, j<OrionPamNewRelicReporter> jVar12) {
        return new OrionPamPaymentsSheetActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectNewRelicReporter(OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity, OrionPamNewRelicReporter orionPamNewRelicReporter) {
        orionPamPaymentsSheetActivity.newRelicReporter = orionPamNewRelicReporter;
    }

    public static void injectPaymentBtnViewModelFactory(OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity, MAViewModelFactory<OrionPamPaymentBtnFeedViewModel> mAViewModelFactory) {
        orionPamPaymentsSheetActivity.paymentBtnViewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity) {
        e.e(orionPamPaymentsSheetActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionPamPaymentsSheetActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionPamPaymentsSheetActivity, (c.b) this.navigationListenerProvider.get());
        e.b(orionPamPaymentsSheetActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionPamPaymentsSheetActivity, (o) this.crashHelperProvider.get());
        e.a(orionPamPaymentsSheetActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionPamPaymentsSheetActivity, (f) this.androidInjectorProvider.get());
        e.h(orionPamPaymentsSheetActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionPamPaymentsSheetActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionPamPaymentsSheetActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectPaymentBtnViewModelFactory(orionPamPaymentsSheetActivity, (MAViewModelFactory) this.paymentBtnViewModelFactoryProvider.get());
        injectNewRelicReporter(orionPamPaymentsSheetActivity, (OrionPamNewRelicReporter) this.newRelicReporterProvider.get());
    }
}
