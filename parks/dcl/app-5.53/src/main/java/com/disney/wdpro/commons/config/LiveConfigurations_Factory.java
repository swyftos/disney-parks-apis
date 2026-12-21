package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.facility.repository.DashboardRepository;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.facility.repository.FinderConfigurationRepository;
import com.disney.wdpro.facility.repository.GlueTextRepository;
import dagger.internal.Factory;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LiveConfigurations_Factory implements Factory<LiveConfigurations> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<AppVersionUtils> appVersionUtilsProvider;
    private final Provider<CacheTTlConfigUtil> cacheTTlConfigUtilProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DashboardRepository> dashboardRepositoryProvider;
    private final Provider<ExperienceRepository> experienceRepositoryProvider;
    private final Provider<FinderConfigurationRepository> finderConfigurationRepositoryProvider;
    private final Provider<GlueTextRepository> glueTextRepositoryProvider;
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;

    public LiveConfigurations_Factory(Provider<ExperienceRepository> provider, Provider<FinderConfigurationRepository> provider2, Provider<GlueTextRepository> provider3, Provider<DashboardRepository> provider4, Provider<AppVersionUtils> provider5, Provider<CacheTTlConfigUtil> provider6, Provider<AnalyticsHelper> provider7, Provider<Context> provider8, Provider<CoroutineDispatcher> provider9) {
        this.experienceRepositoryProvider = provider;
        this.finderConfigurationRepositoryProvider = provider2;
        this.glueTextRepositoryProvider = provider3;
        this.dashboardRepositoryProvider = provider4;
        this.appVersionUtilsProvider = provider5;
        this.cacheTTlConfigUtilProvider = provider6;
        this.analyticsHelperProvider = provider7;
        this.contextProvider = provider8;
        this.ioDispatcherProvider = provider9;
    }

    @Override // javax.inject.Provider
    public LiveConfigurations get() {
        return newInstance(this.experienceRepositoryProvider.get(), this.finderConfigurationRepositoryProvider.get(), this.glueTextRepositoryProvider.get(), this.dashboardRepositoryProvider.get(), this.appVersionUtilsProvider.get(), this.cacheTTlConfigUtilProvider.get(), this.analyticsHelperProvider.get(), this.contextProvider.get(), this.ioDispatcherProvider.get());
    }

    public static LiveConfigurations_Factory create(Provider<ExperienceRepository> provider, Provider<FinderConfigurationRepository> provider2, Provider<GlueTextRepository> provider3, Provider<DashboardRepository> provider4, Provider<AppVersionUtils> provider5, Provider<CacheTTlConfigUtil> provider6, Provider<AnalyticsHelper> provider7, Provider<Context> provider8, Provider<CoroutineDispatcher> provider9) {
        return new LiveConfigurations_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static LiveConfigurations newInstance(ExperienceRepository experienceRepository, FinderConfigurationRepository finderConfigurationRepository, GlueTextRepository glueTextRepository, DashboardRepository dashboardRepository, AppVersionUtils appVersionUtils, CacheTTlConfigUtil cacheTTlConfigUtil, AnalyticsHelper analyticsHelper, Context context, CoroutineDispatcher coroutineDispatcher) {
        return new LiveConfigurations(experienceRepository, finderConfigurationRepository, glueTextRepository, dashboardRepository, appVersionUtils, cacheTTlConfigUtil, analyticsHelper, context, coroutineDispatcher);
    }
}
