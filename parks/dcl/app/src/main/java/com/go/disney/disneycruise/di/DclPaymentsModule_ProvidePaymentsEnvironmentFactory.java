package com.go.disney.disneycruise.di;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvidePaymentsEnvironmentFactory implements Factory<PaymentsEnvironment> {
    private final Provider<DclCommonsEnvironment> dclCommonsEnvironmentProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvidePaymentsEnvironmentFactory(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        this.module = dclPaymentsModule;
        this.dclCommonsEnvironmentProvider = provider;
    }

    @Override // javax.inject.Provider
    public PaymentsEnvironment get() {
        return providePaymentsEnvironment(this.module, this.dclCommonsEnvironmentProvider.get());
    }

    public static DclPaymentsModule_ProvidePaymentsEnvironmentFactory create(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        return new DclPaymentsModule_ProvidePaymentsEnvironmentFactory(dclPaymentsModule, provider);
    }

    public static PaymentsEnvironment providePaymentsEnvironment(DclPaymentsModule dclPaymentsModule, DclCommonsEnvironment dclCommonsEnvironment) {
        return (PaymentsEnvironment) Preconditions.checkNotNullFromProvides(dclPaymentsModule.providePaymentsEnvironment(dclCommonsEnvironment));
    }
}
