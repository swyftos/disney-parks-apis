package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclAtHomeModule_ProvideAuthenticationManagerFactory implements Factory<AuthenticationManager> {
    private final DclAtHomeModule module;

    private DclAtHomeModule_ProvideAuthenticationManagerFactory(DclAtHomeModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public AuthenticationManager get() {
        return provideAuthenticationManager(this.module);
    }

    public static DclAtHomeModule_ProvideAuthenticationManagerFactory create(DclAtHomeModule module) {
        return new DclAtHomeModule_ProvideAuthenticationManagerFactory(module);
    }

    public static AuthenticationManager provideAuthenticationManager(DclAtHomeModule instance) {
        return (AuthenticationManager) Preconditions.checkNotNullFromProvides(instance.getAuthenticationManager());
    }
}
