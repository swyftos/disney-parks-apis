package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.authentication.AuthConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideAuthConfigFactory implements Factory<AuthConfig> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthConfigFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthConfig m1098get() {
        return provideAuthConfig(this.module);
    }

    public static DclPaymentsModule_ProvideAuthConfigFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideAuthConfigFactory(dclPaymentsModule);
    }

    public static AuthConfig provideAuthConfig(DclPaymentsModule dclPaymentsModule) {
        return (AuthConfig) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthConfig());
    }
}
