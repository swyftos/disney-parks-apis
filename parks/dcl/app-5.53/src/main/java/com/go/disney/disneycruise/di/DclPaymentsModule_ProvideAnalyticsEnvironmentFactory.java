package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.AnalyticsEnvironment;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideAnalyticsEnvironmentFactory implements Factory<AnalyticsEnvironment> {
    private final Provider<DclCommonsEnvironment> dclCommonsEnvironmentsProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAnalyticsEnvironmentFactory(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        this.module = dclPaymentsModule;
        this.dclCommonsEnvironmentsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsEnvironment m1096get() {
        return provideAnalyticsEnvironment(this.module, (DclCommonsEnvironment) this.dclCommonsEnvironmentsProvider.get());
    }

    public static DclPaymentsModule_ProvideAnalyticsEnvironmentFactory create(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        return new DclPaymentsModule_ProvideAnalyticsEnvironmentFactory(dclPaymentsModule, provider);
    }

    public static AnalyticsEnvironment provideAnalyticsEnvironment(DclPaymentsModule dclPaymentsModule, DclCommonsEnvironment dclCommonsEnvironment) {
        return (AnalyticsEnvironment) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAnalyticsEnvironment(dclCommonsEnvironment));
    }
}
