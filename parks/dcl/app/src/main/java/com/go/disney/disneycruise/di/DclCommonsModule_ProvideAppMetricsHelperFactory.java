package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideAppMetricsHelperFactory implements Factory<AppMetricsHelper> {
    private final DclCommonsModule module;
    private final Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;

    private DclCommonsModule_ProvideAppMetricsHelperFactory(DclCommonsModule dclCommonsModule, Provider<NewRelicAnalyticsHelper> provider) {
        this.module = dclCommonsModule;
        this.newRelicAnalyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public AppMetricsHelper get() {
        return provideAppMetricsHelper(this.module, this.newRelicAnalyticsHelperProvider.get());
    }

    public static DclCommonsModule_ProvideAppMetricsHelperFactory create(DclCommonsModule dclCommonsModule, Provider<NewRelicAnalyticsHelper> provider) {
        return new DclCommonsModule_ProvideAppMetricsHelperFactory(dclCommonsModule, provider);
    }

    public static AppMetricsHelper provideAppMetricsHelper(DclCommonsModule dclCommonsModule, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return (AppMetricsHelper) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideAppMetricsHelper(newRelicAnalyticsHelper));
    }
}
