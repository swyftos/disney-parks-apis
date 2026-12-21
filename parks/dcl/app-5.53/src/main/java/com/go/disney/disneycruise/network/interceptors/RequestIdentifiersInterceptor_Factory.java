package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class RequestIdentifiersInterceptor_Factory implements Factory<RequestIdentifiersInterceptor> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider;

    private RequestIdentifiersInterceptor_Factory(Provider<ApiHeaderProvider> provider, Provider<RequestMetricsAnalytics> provider2, Provider<GtmConfig> provider3) {
        this.apiHeaderProvider = provider;
        this.requestMetricsAnalyticsProvider = provider2;
        this.gtmConfigProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequestIdentifiersInterceptor m1156get() {
        return newInstance((ApiHeaderProvider) this.apiHeaderProvider.get(), (RequestMetricsAnalytics) this.requestMetricsAnalyticsProvider.get(), (GtmConfig) this.gtmConfigProvider.get());
    }

    public static RequestIdentifiersInterceptor_Factory create(Provider<ApiHeaderProvider> provider, Provider<RequestMetricsAnalytics> provider2, Provider<GtmConfig> provider3) {
        return new RequestIdentifiersInterceptor_Factory(provider, provider2, provider3);
    }

    public static RequestIdentifiersInterceptor newInstance(ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, GtmConfig gtmConfig) {
        return new RequestIdentifiersInterceptor(apiHeaderProvider, requestMetricsAnalytics, gtmConfig);
    }
}
