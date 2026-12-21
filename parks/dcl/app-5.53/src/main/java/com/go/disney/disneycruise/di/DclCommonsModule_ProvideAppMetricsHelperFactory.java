package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideAppMetricsHelperFactory implements Factory<AppMetricsHelper> {
    private final DclCommonsModule module;
    private final Provider<NewRelicAnalyticsHelper> newRelicAnalyticsHelperProvider;

    private DclCommonsModule_ProvideAppMetricsHelperFactory(DclCommonsModule dclCommonsModule, Provider<NewRelicAnalyticsHelper> provider) {
        this.module = dclCommonsModule;
        this.newRelicAnalyticsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AppMetricsHelper m1059get() {
        return provideAppMetricsHelper(this.module, (NewRelicAnalyticsHelper) this.newRelicAnalyticsHelperProvider.get());
    }

    public static DclCommonsModule_ProvideAppMetricsHelperFactory create(DclCommonsModule dclCommonsModule, Provider<NewRelicAnalyticsHelper> provider) {
        return new DclCommonsModule_ProvideAppMetricsHelperFactory(dclCommonsModule, provider);
    }

    public static AppMetricsHelper provideAppMetricsHelper(DclCommonsModule dclCommonsModule, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        return (AppMetricsHelper) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideAppMetricsHelper(newRelicAnalyticsHelper));
    }
}
