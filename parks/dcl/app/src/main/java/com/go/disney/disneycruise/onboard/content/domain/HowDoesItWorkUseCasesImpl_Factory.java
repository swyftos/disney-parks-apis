package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.mapper.HowDoesItWorkMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.HowDoesItWorkRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HowDoesItWorkUseCasesImpl_Factory implements Factory<HowDoesItWorkUseCasesImpl> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;
    private final Provider<HowDoesItWorkMapper> howDoesItWorkMapperProvider;
    private final Provider<HowDoesItWorkRepository> howDoesItWorkRepositoryProvider;

    private HowDoesItWorkUseCasesImpl_Factory(Provider<HowDoesItWorkRepository> howDoesItWorkRepositoryProvider, Provider<HowDoesItWorkMapper> howDoesItWorkMapperProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.howDoesItWorkRepositoryProvider = howDoesItWorkRepositoryProvider;
        this.howDoesItWorkMapperProvider = howDoesItWorkMapperProvider;
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public HowDoesItWorkUseCasesImpl get() {
        return newInstance(this.howDoesItWorkRepositoryProvider.get(), this.howDoesItWorkMapperProvider.get(), this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static HowDoesItWorkUseCasesImpl_Factory create(Provider<HowDoesItWorkRepository> howDoesItWorkRepositoryProvider, Provider<HowDoesItWorkMapper> howDoesItWorkMapperProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new HowDoesItWorkUseCasesImpl_Factory(howDoesItWorkRepositoryProvider, howDoesItWorkMapperProvider, contentMetricsAnalyticsHelperProvider);
    }

    public static HowDoesItWorkUseCasesImpl newInstance(HowDoesItWorkRepository howDoesItWorkRepository, HowDoesItWorkMapper howDoesItWorkMapper, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new HowDoesItWorkUseCasesImpl(howDoesItWorkRepository, howDoesItWorkMapper, contentMetricsAnalyticsHelper);
    }
}
