package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.go.disney.disneycruise.paymentmethod.DclCommonsEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideAuthEnvironmentFactory implements Factory<AuthEnvironment> {
    private final Provider<DclCommonsEnvironment> dclCommonsEnvironmentsProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthEnvironmentFactory(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        this.module = dclPaymentsModule;
        this.dclCommonsEnvironmentsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthEnvironment m1099get() {
        return provideAuthEnvironment(this.module, (DclCommonsEnvironment) this.dclCommonsEnvironmentsProvider.get());
    }

    public static DclPaymentsModule_ProvideAuthEnvironmentFactory create(DclPaymentsModule dclPaymentsModule, Provider<DclCommonsEnvironment> provider) {
        return new DclPaymentsModule_ProvideAuthEnvironmentFactory(dclPaymentsModule, provider);
    }

    public static AuthEnvironment provideAuthEnvironment(DclPaymentsModule dclPaymentsModule, DclCommonsEnvironment dclCommonsEnvironment) {
        return (AuthEnvironment) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthEnvironment(dclCommonsEnvironment));
    }
}
