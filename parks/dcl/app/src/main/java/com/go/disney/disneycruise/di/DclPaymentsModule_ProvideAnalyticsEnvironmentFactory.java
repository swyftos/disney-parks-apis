package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.AnalyticsEnvironment;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideAnalyticsEnvironmentFactory implements Factory<AnalyticsEnvironment> {
    private final Provider<DclCommonsEnvironment> dclCommonsEnvironmentsProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAnalyticsEnvironmentFactory(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        this.module = dclPaymentsModule;
        this.dclCommonsEnvironmentsProvider = provider;
    }

    @Override // javax.inject.Provider
    public AnalyticsEnvironment get() {
        return provideAnalyticsEnvironment(this.module, this.dclCommonsEnvironmentsProvider.get());
    }

    public static DclPaymentsModule_ProvideAnalyticsEnvironmentFactory create(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        return new DclPaymentsModule_ProvideAnalyticsEnvironmentFactory(dclPaymentsModule, provider);
    }

    public static AnalyticsEnvironment provideAnalyticsEnvironment(DclPaymentsModule dclPaymentsModule, DclCommonsEnvironment dclCommonsEnvironment) {
        return (AnalyticsEnvironment) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAnalyticsEnvironment(dclCommonsEnvironment));
    }
}
