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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationPresenter m447get() {
        return reservationPresenter(this.module, (DclApiClientHelper) this.dclApiClientHelperProvider.get(), (AtHomeConfigPreference) this.environmentProvider.get(), (ApiHeaderProvider) this.apiHeaderProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (RequestMetricsAnalytics) this.requestMetricsAnalyticsProvider.get(), (ResponseErrorHelper) this.responseErrorHelperProvider.get());
    }

    public static DCLProfileModule_ReservationPresenterFactory create(DCLProfileModule module, Provider<DclApiClientHelper> dclApiClientHelperProvider, Provider<AtHomeConfigPreference> environmentProvider, Provider<ApiHeaderProvider> apiHeaderProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<RequestMetricsAnalytics> requestMetricsAnalyticsProvider, Provider<ResponseErrorHelper> responseErrorHelperProvider) {
        return new DCLProfileModule_ReservationPresenterFactory(module, dclApiClientHelperProvider, environmentProvider, apiHeaderProvider, atHomeAnalyticsProvider, requestMetricsAnalyticsProvider, responseErrorHelperProvider);
    }

    public static ReservationPresenter reservationPresenter(DCLProfileModule instance, DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        return (ReservationPresenter) Preconditions.checkNotNullFromProvides(instance.reservationPresenter(dclApiClientHelper, environment, apiHeaderProvider, atHomeAnalytics, requestMetricsAnalytics, responseErrorHelper));
    }
}
