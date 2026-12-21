package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.presenter.CheckAuthPresenter;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_CheckAuthPresenterFactory implements Factory<CheckAuthPresenter> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> authEnvironmentProvider;
    private final Provider<DclApiClientHelper> dclApiClientHelperProvider;
    private final DCLProfileModule module;
    private final Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider;
    private final Provider<ResponseErrorHelper> responseErrorHelperProvider;

    private DCLProfileModule_CheckAuthPresenterFactory(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> authEnvironmentProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        this.module = module;
        this.dclApiClientHelperProvider = dclApiClientHelperProvider;
        this.authEnvironmentProvider = authEnvironmentProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.requestMetricsAnalyticsProvider = requestMetricsAnalyticsProvider;
        this.responseErrorHelperProvider = responseErrorHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckAuthPresenter m422get() {
        return checkAuthPresenter(this.module, (DclApiClientHelper) this.dclApiClientHelperProvider.get(), (AtHomeConfigPreference) this.authEnvironmentProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (ApiHeaderProvider) this.apiHeaderProvider.get(), (RequestMetricsAnalytics) this.requestMetricsAnalyticsProvider.get(), (ResponseErrorHelper) this.responseErrorHelperProvider.get());
    }

    public static DCLProfileModule_CheckAuthPresenterFactory create(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> authEnvironmentProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        return new DCLProfileModule_CheckAuthPresenterFactory(module, dclApiClientHelperProvider, authEnvironmentProvider, atHomeAnalyticsProvider, apiHeaderProvider, requestMetricsAnalyticsProvider, responseErrorHelperProvider);
    }

    public static CheckAuthPresenter checkAuthPresenter(DCLProfileModule instance, DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference authEnvironment, AtHomeAnalytics atHomeAnalytics, ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        return (CheckAuthPresenter) Preconditions.checkNotNullFromProvides(instance.checkAuthPresenter(dclApiClientHelper, authEnvironment, atHomeAnalytics, apiHeaderProvider, requestMetricsAnalytics, responseErrorHelper));
    }
}
