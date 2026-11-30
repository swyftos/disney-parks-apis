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

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public CheckAuthPresenter get() {
        return checkAuthPresenter(this.module, this.dclApiClientHelperProvider.get(), this.authEnvironmentProvider.get(), this.atHomeAnalyticsProvider.get(), this.apiHeaderProvider.get(), this.requestMetricsAnalyticsProvider.get(), this.responseErrorHelperProvider.get());
    }

    public static DCLProfileModule_CheckAuthPresenterFactory create(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> authEnvironmentProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        return new DCLProfileModule_CheckAuthPresenterFactory(module, dclApiClientHelperProvider, authEnvironmentProvider, atHomeAnalyticsProvider, apiHeaderProvider, requestMetricsAnalyticsProvider, responseErrorHelperProvider);
    }

    public static CheckAuthPresenter checkAuthPresenter(DCLProfileModule instance, DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference authEnvironment, AtHomeAnalytics atHomeAnalytics, ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        return (CheckAuthPresenter) Preconditions.checkNotNullFromProvides(instance.checkAuthPresenter(dclApiClientHelper, authEnvironment, atHomeAnalytics, apiHeaderProvider, requestMetricsAnalytics, responseErrorHelper));
    }
}
