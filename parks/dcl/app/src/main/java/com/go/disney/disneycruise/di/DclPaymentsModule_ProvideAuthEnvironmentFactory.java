package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideAuthEnvironmentFactory implements Factory<AuthEnvironment> {
    private final Provider<DclCommonsEnvironment> dclCommonsEnvironmentsProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthEnvironmentFactory(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        this.module = dclPaymentsModule;
        this.dclCommonsEnvironmentsProvider = provider;
    }

    @Override // javax.inject.Provider
    public AuthEnvironment get() {
        return provideAuthEnvironment(this.module, this.dclCommonsEnvironmentsProvider.get());
    }

    public static DclPaymentsModule_ProvideAuthEnvironmentFactory create(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        return new DclPaymentsModule_ProvideAuthEnvironmentFactory(dclPaymentsModule, provider);
    }

    public static AuthEnvironment provideAuthEnvironment(DclPaymentsModule dclPaymentsModule, DclCommonsEnvironment dclCommonsEnvironment) {
        return (AuthEnvironment) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthEnvironment(dclCommonsEnvironment));
    }
}
