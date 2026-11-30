package com.disney.wdpro.shdr.push_lib.di;

import android.content.Context;
import com.disney.wdpro.commons.push.model.PushEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.shdr.push_lib.manager.PushManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PushModule_ProvidePushManagerFactory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<PushEnvironment> environmentProvider;
    private final PushModule module;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public PushModule_ProvidePushManagerFactory(PushModule pushModule, Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<PushEnvironment> provider3) {
        this.module = pushModule;
        this.contextProvider = provider;
        this.oAuthApiClientProvider = provider2;
        this.environmentProvider = provider3;
    }

    public static PushModule_ProvidePushManagerFactory create(PushModule pushModule, Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<PushEnvironment> provider3) {
        return new PushModule_ProvidePushManagerFactory(pushModule, provider, provider2, provider3);
    }

    public static PushManager provideInstance(PushModule pushModule, Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<PushEnvironment> provider3) {
        return proxyProvidePushManager(pushModule, provider.get(), provider2.get(), provider3.get());
    }

    public static PushManager proxyProvidePushManager(PushModule pushModule, Context context, OAuthApiClient oAuthApiClient, PushEnvironment pushEnvironment) {
        return (PushManager) Preconditions.checkNotNull(pushModule.providePushManager(context, oAuthApiClient, pushEnvironment), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public PushManager get() {
        return provideInstance(this.module, this.contextProvider, this.oAuthApiClientProvider, this.environmentProvider);
    }
}
