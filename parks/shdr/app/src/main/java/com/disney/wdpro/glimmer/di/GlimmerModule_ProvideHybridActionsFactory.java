package com.disney.wdpro.glimmer.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.HashMap;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerModule_ProvideHybridActionsFactory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final GlimmerModule module;

    public GlimmerModule_ProvideHybridActionsFactory(GlimmerModule glimmerModule, Provider provider) {
        this.module = glimmerModule;
        this.authenticationManagerProvider = provider;
    }

    public static GlimmerModule_ProvideHybridActionsFactory create(GlimmerModule glimmerModule, Provider provider) {
        return new GlimmerModule_ProvideHybridActionsFactory(glimmerModule, provider);
    }

    public static HashMap provideInstance(GlimmerModule glimmerModule, Provider provider) {
        return proxyProvideHybridActions(glimmerModule, (AuthenticationManager) provider.get());
    }

    public static HashMap proxyProvideHybridActions(GlimmerModule glimmerModule, AuthenticationManager authenticationManager) {
        return (HashMap) Preconditions.checkNotNull(glimmerModule.provideHybridActions(authenticationManager), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public HashMap get() {
        return provideInstance(this.module, this.authenticationManagerProvider);
    }
}
