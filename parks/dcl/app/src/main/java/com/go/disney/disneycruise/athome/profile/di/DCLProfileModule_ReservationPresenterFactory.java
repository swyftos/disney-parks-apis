package com.go.disney.disneycruise.athome.profile.di;

import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.presenter.ReservationPresenter;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ReservationPresenterFactory implements Factory<ReservationPresenter> {
    private final Provider<ApiHeaderProvider> apiHeaderProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<DclApiClientHelper> dclApiClientHelperProvider;
    private final Provider<AtHomeConfigPreference> environmentProvider;
    private final DCLProfileModule module;
    private final Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider;
    private final Provider<ResponseErrorHelper> responseErrorHelperProvider;

    private DCLProfileModule_ReservationPresenterFactory(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> environmentProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        this.module = module;
        this.dclApiClientHelperProvider = dclApiClientHelperProvider;
        this.environmentProvider = environmentProvider;
        this.apiHeaderProvider = apiHeaderProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.requestMetricsAnalyticsProvider = requestMetricsAnalyticsProvider;
        this.responseErrorHelperProvider = responseErrorHelperProvider;
    }

    @Override // javax.inject.Provider
    public ReservationPresenter get() {
        return reservationPresenter(this.module, this.dclApiClientHelperProvider.get(), this.environmentProvider.get(), this.apiHeaderProvider.get(), this.atHomeAnalyticsProvider.get(), this.requestMetricsAnalyticsProvider.get(), this.responseErrorHelperProvider.get());
    }

    public static DCLProfileModule_ReservationPresenterFactory create(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> environmentProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        return new DCLProfileModule_ReservationPresenterFactory(module, dclApiClientHelperProvider, environmentProvider, apiHeaderProvider, atHomeAnalyticsProvider, requestMetricsAnalyticsProvider, responseErrorHelperProvider);
    }

    public static ReservationPresenter reservationPresenter(DCLProfileModule instance, DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        return (ReservationPresenter) Preconditions.checkNotNullFromProvides(instance.reservationPresenter(dclApiClientHelper, environment, apiHeaderProvider, atHomeAnalytics, requestMetricsAnalytics, responseErrorHelper));
    }
}
