package com.go.disney.disneycruise.athome.ewcs;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class EwcsConsentTokenFetcher_Factory implements Factory<EwcsConsentTokenFetcher> {
    private final Provider<EwcsIntegrationAnalytics> analyticsProvider;
    private final Provider<ConsentTokenProvider> consentTokenProvider;
    private final Provider<ConsentTokenErrorClassifier> errorClassifierProvider;

    private EwcsConsentTokenFetcher_Factory(Provider<ConsentTokenProvider> consentTokenProvider, Provider<EwcsIntegrationAnalytics> analyticsProvider, Provider<ConsentTokenErrorClassifier> errorClassifierProvider) {
        this.consentTokenProvider = consentTokenProvider;
        this.analyticsProvider = analyticsProvider;
        this.errorClassifierProvider = errorClassifierProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EwcsConsentTokenFetcher m316get() {
        return newInstance((ConsentTokenProvider) this.consentTokenProvider.get(), (EwcsIntegrationAnalytics) this.analyticsProvider.get(), (ConsentTokenErrorClassifier) this.errorClassifierProvider.get());
    }

    public static EwcsConsentTokenFetcher_Factory create(Provider<ConsentTokenProvider> consentTokenProvider, Provider<EwcsIntegrationAnalytics> analyticsProvider, Provider<ConsentTokenErrorClassifier> errorClassifierProvider) {
        return new EwcsConsentTokenFetcher_Factory(consentTokenProvider, analyticsProvider, errorClassifierProvider);
    }

    public static EwcsConsentTokenFetcher newInstance(ConsentTokenProvider consentTokenProvider, EwcsIntegrationAnalytics analytics, ConsentTokenErrorClassifier errorClassifier) {
        return new EwcsConsentTokenFetcher(consentTokenProvider, analytics, errorClassifier);
    }
}
