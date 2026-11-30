package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentMethodAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PaymentMethodViewModel_Factory implements Factory<PaymentMethodViewModel> {
    private final Provider<OnBoardDclRouter> onBoardDclRouterProvider;
    private final Provider<PaymentMethodAnalytics> paymentMethodAnalyticsProvider;
    private final Provider<PaymentMethodRepository> repositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private PaymentMethodViewModel_Factory(Provider<PaymentMethodRepository> repositoryProvider, Provider<OnBoardDclRouter> onBoardDclRouterProvider, Provider<ResourceProvider> resourceProvider, Provider<PaymentMethodAnalytics> paymentMethodAnalyticsProvider) {
        this.repositoryProvider = repositoryProvider;
        this.onBoardDclRouterProvider = onBoardDclRouterProvider;
        this.resourceProvider = resourceProvider;
        this.paymentMethodAnalyticsProvider = paymentMethodAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public PaymentMethodViewModel get() {
        return newInstance(this.repositoryProvider.get(), this.onBoardDclRouterProvider.get(), this.resourceProvider.get(), this.paymentMethodAnalyticsProvider.get());
    }

    public static PaymentMethodViewModel_Factory create(Provider<PaymentMethodRepository> repositoryProvider, Provider<OnBoardDclRouter> onBoardDclRouterProvider, Provider<ResourceProvider> resourceProvider, Provider<PaymentMethodAnalytics> paymentMethodAnalyticsProvider) {
        return new PaymentMethodViewModel_Factory(repositoryProvider, onBoardDclRouterProvider, resourceProvider, paymentMethodAnalyticsProvider);
    }

    public static PaymentMethodViewModel newInstance(PaymentMethodRepository repository, OnBoardDclRouter onBoardDclRouter, ResourceProvider resourceProvider, PaymentMethodAnalytics paymentMethodAnalytics) {
        return new PaymentMethodViewModel(repository, onBoardDclRouter, resourceProvider, paymentMethodAnalytics);
    }
}
