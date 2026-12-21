package com.go.disney.disneycruise.di;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvidePaymentsEnvironmentFactory implements Factory<PaymentsEnvironment> {
    private final Provider<DclCommonsEnvironment> dclCommonsEnvironmentProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvidePaymentsEnvironmentFactory(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        this.module = dclPaymentsModule;
        this.dclCommonsEnvironmentProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentsEnvironment m1108get() {
        return providePaymentsEnvironment(this.module, (DclCommonsEnvironment) this.dclCommonsEnvironmentProvider.get());
    }

    public static DclPaymentsModule_ProvidePaymentsEnvironmentFactory create(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        return new DclPaymentsModule_ProvidePaymentsEnvironmentFactory(dclPaymentsModule, provider);
    }

    public static PaymentsEnvironment providePaymentsEnvironment(DclPaymentsModule dclPaymentsModule, DclCommonsEnvironment dclCommonsEnvironment) {
        return (PaymentsEnvironment) Preconditions.checkNotNullFromProvides(dclPaymentsModule.providePaymentsEnvironment(dclCommonsEnvironment));
    }
}
