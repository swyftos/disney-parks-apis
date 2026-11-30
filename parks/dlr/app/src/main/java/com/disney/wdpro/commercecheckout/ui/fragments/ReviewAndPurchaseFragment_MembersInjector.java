package com.disney.wdpro.commercecheckout.ui.fragments;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsManagerFactory;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentWidgetHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ReviewAndPurchasePresenter;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReviewAndPurchaseFragment_MembersInjector implements sk0.b<ReviewAndPurchaseFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<AnalyticsManagerFactory> analyticsManagerFactoryProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<PaymentWidgetHandler> paymentWidgetHandlerProvider;
    private final tk0.j<ProfileConfiguration> profileConfigurationProvider;
    private final tk0.j<v> reachabilityMonitorProvider;
    private final tk0.j<ReviewAndPurchasePresenter> reviewAndPurchasePresenterProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private ReviewAndPurchaseFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<ReviewAndPurchasePresenter> jVar10, tk0.j<ProfileConfiguration> jVar11, tk0.j<AnalyticsManagerFactory> jVar12, tk0.j<PaymentWidgetHandler> jVar13, tk0.j<com.disney.wdpro.commons.monitor.l> jVar14, tk0.j<com.disney.wdpro.commons.n> jVar15, tk0.j<v> jVar16) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.checkoutResourceManagerProvider = jVar9;
        this.reviewAndPurchasePresenterProvider = jVar10;
        this.profileConfigurationProvider = jVar11;
        this.analyticsManagerFactoryProvider = jVar12;
        this.paymentWidgetHandlerProvider = jVar13;
        this.locationMonitorProvider = jVar14;
        this.parkAppConfigurationProvider = jVar15;
        this.reachabilityMonitorProvider = jVar16;
    }

    public static sk0.b<ReviewAndPurchaseFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<ReviewAndPurchasePresenter> jVar10, tk0.j<ProfileConfiguration> jVar11, tk0.j<AnalyticsManagerFactory> jVar12, tk0.j<PaymentWidgetHandler> jVar13, tk0.j<com.disney.wdpro.commons.monitor.l> jVar14, tk0.j<com.disney.wdpro.commons.n> jVar15, tk0.j<v> jVar16) {
        return new ReviewAndPurchaseFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16);
    }

    public static void injectAnalyticsManagerFactory(ReviewAndPurchaseFragment reviewAndPurchaseFragment, AnalyticsManagerFactory analyticsManagerFactory) {
        reviewAndPurchaseFragment.analyticsManagerFactory = analyticsManagerFactory;
    }

    public static void injectLocationMonitor(ReviewAndPurchaseFragment reviewAndPurchaseFragment, com.disney.wdpro.commons.monitor.l lVar) {
        reviewAndPurchaseFragment.locationMonitor = lVar;
    }

    public static void injectParkAppConfiguration(ReviewAndPurchaseFragment reviewAndPurchaseFragment, com.disney.wdpro.commons.n nVar) {
        reviewAndPurchaseFragment.parkAppConfiguration = nVar;
    }

    public static void injectPaymentWidgetHandler(ReviewAndPurchaseFragment reviewAndPurchaseFragment, PaymentWidgetHandler paymentWidgetHandler) {
        reviewAndPurchaseFragment.paymentWidgetHandler = paymentWidgetHandler;
    }

    public static void injectProfileConfiguration(ReviewAndPurchaseFragment reviewAndPurchaseFragment, ProfileConfiguration profileConfiguration) {
        reviewAndPurchaseFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectReachabilityMonitor(ReviewAndPurchaseFragment reviewAndPurchaseFragment, v vVar) {
        reviewAndPurchaseFragment.reachabilityMonitor = vVar;
    }

    public static void injectReviewAndPurchasePresenter(ReviewAndPurchaseFragment reviewAndPurchaseFragment, ReviewAndPurchasePresenter reviewAndPurchasePresenter) {
        reviewAndPurchaseFragment.reviewAndPurchasePresenter = reviewAndPurchasePresenter;
    }

    public void injectMembers(ReviewAndPurchaseFragment reviewAndPurchaseFragment) {
        com.disney.wdpro.commons.g.d(reviewAndPurchaseFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(reviewAndPurchaseFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(reviewAndPurchaseFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(reviewAndPurchaseFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(reviewAndPurchaseFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(reviewAndPurchaseFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(reviewAndPurchaseFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(reviewAndPurchaseFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(reviewAndPurchaseFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectReviewAndPurchasePresenter(reviewAndPurchaseFragment, (ReviewAndPurchasePresenter) this.reviewAndPurchasePresenterProvider.get());
        injectProfileConfiguration(reviewAndPurchaseFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectAnalyticsManagerFactory(reviewAndPurchaseFragment, (AnalyticsManagerFactory) this.analyticsManagerFactoryProvider.get());
        injectPaymentWidgetHandler(reviewAndPurchaseFragment, (PaymentWidgetHandler) this.paymentWidgetHandlerProvider.get());
        injectLocationMonitor(reviewAndPurchaseFragment, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
        injectParkAppConfiguration(reviewAndPurchaseFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        injectReachabilityMonitor(reviewAndPurchaseFragment, (v) this.reachabilityMonitorProvider.get());
    }
}
