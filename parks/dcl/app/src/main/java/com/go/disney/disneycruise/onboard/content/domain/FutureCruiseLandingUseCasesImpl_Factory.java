package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.data.mapper.FutureCruiseLandingMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseLandingUseCasesImpl_Factory implements Factory<FutureCruiseLandingUseCasesImpl> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;
    private final Provider<FutureCruiseLandingMapper> futureCruiseLandingMapperProvider;
    private final Provider<FutureCruiseRepository> futureCruiseRepositoryProvider;
    private final Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider;

    private FutureCruiseLandingUseCasesImpl_Factory(Provider<FutureCruiseRepository> futureCruiseRepositoryProvider, Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider, Provider<FutureCruiseLandingMapper> futureCruiseLandingMapperProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.futureCruiseRepositoryProvider = futureCruiseRepositoryProvider;
        this.selectedVoyageDayDataSourceProvider = selectedVoyageDayDataSourceProvider;
        this.futureCruiseLandingMapperProvider = futureCruiseLandingMapperProvider;
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseLandingUseCasesImpl get() {
        return newInstance(this.futureCruiseRepositoryProvider.get(), this.selectedVoyageDayDataSourceProvider.get(), this.futureCruiseLandingMapperProvider.get(), this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static FutureCruiseLandingUseCasesImpl_Factory create(Provider<FutureCruiseRepository> futureCruiseRepositoryProvider, Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider, Provider<FutureCruiseLandingMapper> futureCruiseLandingMapperProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new FutureCruiseLandingUseCasesImpl_Factory(futureCruiseRepositoryProvider, selectedVoyageDayDataSourceProvider, futureCruiseLandingMapperProvider, contentMetricsAnalyticsHelperProvider);
    }

    public static FutureCruiseLandingUseCasesImpl newInstance(FutureCruiseRepository futureCruiseRepository, SelectedVoyageDayDataSource selectedVoyageDayDataSource, FutureCruiseLandingMapper futureCruiseLandingMapper, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new FutureCruiseLandingUseCasesImpl(futureCruiseRepository, selectedVoyageDayDataSource, futureCruiseLandingMapper, contentMetricsAnalyticsHelper);
    }
}
