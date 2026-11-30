package com.disney.wdpro.park;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.httpclient.authentication.ParkAuthenticationManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideAuthenticationManagerFactory implements Factory {
    private final Provider<ParkAuthenticationManager> authenticationManagerProvider;
    private final ParkLibModule module;

    public ParkLibModule_ProvideAuthenticationManagerFactory(ParkLibModule parkLibModule, Provider<ParkAuthenticationManager> provider) {
        this.module = parkLibModule;
        this.authenticationManagerProvider = provider;
    }

    public static ParkLibModule_ProvideAuthenticationManagerFactory create(ParkLibModule parkLibModule, Provider<ParkAuthenticationManager> provider) {
        return new ParkLibModule_ProvideAuthenticationManagerFactory(parkLibModule, provider);
    }

    public static AuthenticationManager provideInstance(ParkLibModule parkLibModule, Provider<ParkAuthenticationManager> provider) {
        return proxyProvideAuthenticationManager(parkLibModule, provider.get());
    }

    public static AuthenticationManager proxyProvideAuthenticationManager(ParkLibModule parkLibModule, ParkAuthenticationManager parkAuthenticationManager) {
        return (AuthenticationManager) Preconditions.checkNotNull(parkLibModule.provideAuthenticationManager(parkAuthenticationManager), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public AuthenticationManager get() {
        return provideInstance(this.module, this.authenticationManagerProvider);
    }
}
