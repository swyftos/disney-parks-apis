package com.disney.wdpro.dine.mvvm.booking.confirm;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.view.DineStackActivity_MembersInjector;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.mvvm.dpay.PaymentDpayWidgetHandler;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.support.activities.m;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivity_MembersInjector implements sk0.b<BookingConfirmActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> bookingActivityViewModelFactoryProvider;
    private final j<BookingConfirmActivityNavigator> bookingConfirmActivityNavigatorProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> commonActivityViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> headerViewModelFactoryProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<PaymentDpayWidgetHandler> paymentDpayWidgetHandlerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private BookingConfirmActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14, j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> jVar15, j<PaymentDpayWidgetHandler> jVar16, j<BookingConfirmActivityNavigator> jVar17) {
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
        this.remoteConfigurationProvider = jVar12;
        this.commonActivityViewModelFactoryProvider = jVar13;
        this.headerViewModelFactoryProvider = jVar14;
        this.bookingActivityViewModelFactoryProvider = jVar15;
        this.paymentDpayWidgetHandlerProvider = jVar16;
        this.bookingConfirmActivityNavigatorProvider = jVar17;
    }

    public static sk0.b<BookingConfirmActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.fnb.commons.k<CommonActivityViewModel>> jVar13, j<com.disney.wdpro.fnb.commons.k<HeaderViewModel>> jVar14, j<com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel>> jVar15, j<PaymentDpayWidgetHandler> jVar16, j<BookingConfirmActivityNavigator> jVar17) {
        return new BookingConfirmActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectBookingActivityViewModelFactory(BookingConfirmActivity bookingConfirmActivity, com.disney.wdpro.fnb.commons.k<BookingConfirmActivityViewModel> kVar) {
        bookingConfirmActivity.bookingActivityViewModelFactory = kVar;
    }

    public static void injectBookingConfirmActivityNavigator(BookingConfirmActivity bookingConfirmActivity, BookingConfirmActivityNavigator bookingConfirmActivityNavigator) {
        bookingConfirmActivity.bookingConfirmActivityNavigator = bookingConfirmActivityNavigator;
    }

    public static void injectPaymentDpayWidgetHandler(BookingConfirmActivity bookingConfirmActivity, PaymentDpayWidgetHandler paymentDpayWidgetHandler) {
        bookingConfirmActivity.paymentDpayWidgetHandler = paymentDpayWidgetHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectMembers(BookingConfirmActivity bookingConfirmActivity) {
        e.e(bookingConfirmActivity, (StickyEventBus) this.busProvider.get());
        e.d(bookingConfirmActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(bookingConfirmActivity, (c.b) this.navigationListenerProvider.get());
        e.b(bookingConfirmActivity, (k) this.analyticsHelperProvider.get());
        e.f(bookingConfirmActivity, (o) this.crashHelperProvider.get());
        e.a(bookingConfirmActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(bookingConfirmActivity, (f) this.androidInjectorProvider.get());
        e.h(bookingConfirmActivity, (Optional) this.screenReporterProvider.get());
        e.i(bookingConfirmActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(bookingConfirmActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        m.a(bookingConfirmActivity, (x) this.timeProvider.get());
        DineStackActivity_MembersInjector.injectRemoteConfiguration(bookingConfirmActivity, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        DineStackActivity_MembersInjector.injectCommonActivityViewModelFactory(bookingConfirmActivity, (com.disney.wdpro.fnb.commons.k) this.commonActivityViewModelFactoryProvider.get());
        DineStackActivity_MembersInjector.injectHeaderViewModelFactory(bookingConfirmActivity, (com.disney.wdpro.fnb.commons.k) this.headerViewModelFactoryProvider.get());
        injectBookingActivityViewModelFactory(bookingConfirmActivity, (com.disney.wdpro.fnb.commons.k) this.bookingActivityViewModelFactoryProvider.get());
        injectPaymentDpayWidgetHandler(bookingConfirmActivity, (PaymentDpayWidgetHandler) this.paymentDpayWidgetHandlerProvider.get());
        injectBookingConfirmActivityNavigator(bookingConfirmActivity, (BookingConfirmActivityNavigator) this.bookingConfirmActivityNavigatorProvider.get());
    }
}
