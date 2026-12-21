package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.mapper.HowDoesItWorkMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.HowDoesItWorkRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HowDoesItWorkUseCasesImpl_Factory implements Factory<HowDoesItWorkUseCasesImpl> {
    private final Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider;
    private final Provider<HowDoesItWorkMapper> howDoesItWorkMapperProvider;
    private final Provider<HowDoesItWorkRepository> howDoesItWorkRepositoryProvider;

    private HowDoesItWorkUseCasesImpl_Factory(Provider<HowDoesItWorkRepository> howDoesItWorkRepositoryProvider, Provider<HowDoesItWorkMapper> howDoesItWorkMapperProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        this.howDoesItWorkRepositoryProvider = howDoesItWorkRepositoryProvider;
        this.howDoesItWorkMapperProvider = howDoesItWorkMapperProvider;
        this.contentMetricsAnalyticsHelperProvider = contentMetricsAnalyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HowDoesItWorkUseCasesImpl m1243get() {
        return newInstance((HowDoesItWorkRepository) this.howDoesItWorkRepositoryProvider.get(), (HowDoesItWorkMapper) this.howDoesItWorkMapperProvider.get(), (ContentMetricsAnalyticsHelper) this.contentMetricsAnalyticsHelperProvider.get());
    }

    public static HowDoesItWorkUseCasesImpl_Factory create(Provider<HowDoesItWorkRepository> howDoesItWorkRepositoryProvider, Provider<HowDoesItWorkMapper> howDoesItWorkMapperProvider, Provider<ContentMetricsAnalyticsHelper> contentMetricsAnalyticsHelperProvider) {
        return new HowDoesItWorkUseCasesImpl_Factory(howDoesItWorkRepositoryProvider, howDoesItWorkMapperProvider, contentMetricsAnalyticsHelperProvider);
    }

    public static HowDoesItWorkUseCasesImpl newInstance(HowDoesItWorkRepository howDoesItWorkRepository, HowDoesItWorkMapper howDoesItWorkMapper, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        return new HowDoesItWorkUseCasesImpl(howDoesItWorkRepository, howDoesItWorkMapper, contentMetricsAnalyticsHelper);
    }
}
