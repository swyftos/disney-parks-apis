package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentMethodAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentMethodViewModel m1471get() {
        return newInstance((PaymentMethodRepository) this.repositoryProvider.get(), (OnBoardDclRouter) this.onBoardDclRouterProvider.get(), (ResourceProvider) this.resourceProvider.get(), (PaymentMethodAnalytics) this.paymentMethodAnalyticsProvider.get());
    }

    public static PaymentMethodViewModel_Factory create(Provider<PaymentMethodRepository> repositoryProvider, Provider<OnBoardDclRouter> onBoardDclRouterProvider, Provider<ResourceProvider> resourceProvider, Provider<PaymentMethodAnalytics> paymentMethodAnalyticsProvider) {
        return new PaymentMethodViewModel_Factory(repositoryProvider, onBoardDclRouterProvider, resourceProvider, paymentMethodAnalyticsProvider);
    }

    public static PaymentMethodViewModel newInstance(PaymentMethodRepository repository, OnBoardDclRouter onBoardDclRouter, ResourceProvider resourceProvider, PaymentMethodAnalytics paymentMethodAnalytics) {
        return new PaymentMethodViewModel(repository, onBoardDclRouter, resourceProvider, paymentMethodAnalytics);
    }
}
