package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentContentPageAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PaymentRichTextScreenViewModel_Factory implements Factory<PaymentRichTextScreenViewModel> {
    private final Provider<PaymentContentPageAnalytics> paymentContentPageAnalyticsProvider;
    private final Provider<PaymentMethodRepository> repositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private PaymentRichTextScreenViewModel_Factory(Provider<PaymentMethodRepository> repositoryProvider, Provider<PaymentContentPageAnalytics> paymentContentPageAnalyticsProvider, Provider<ResourceProvider> resourceProvider) {
        this.repositoryProvider = repositoryProvider;
        this.paymentContentPageAnalyticsProvider = paymentContentPageAnalyticsProvider;
        this.resourceProvider = resourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentRichTextScreenViewModel m1472get() {
        return newInstance((PaymentMethodRepository) this.repositoryProvider.get(), (PaymentContentPageAnalytics) this.paymentContentPageAnalyticsProvider.get(), (ResourceProvider) this.resourceProvider.get());
    }

    public static PaymentRichTextScreenViewModel_Factory create(Provider<PaymentMethodRepository> repositoryProvider, Provider<PaymentContentPageAnalytics> paymentContentPageAnalyticsProvider, Provider<ResourceProvider> resourceProvider) {
        return new PaymentRichTextScreenViewModel_Factory(repositoryProvider, paymentContentPageAnalyticsProvider, resourceProvider);
    }

    public static PaymentRichTextScreenViewModel newInstance(PaymentMethodRepository repository, PaymentContentPageAnalytics paymentContentPageAnalytics, ResourceProvider resourceProvider) {
        return new PaymentRichTextScreenViewModel(repository, paymentContentPageAnalytics, resourceProvider);
    }
}
