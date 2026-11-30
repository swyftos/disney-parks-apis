package com.disney.wdpro.shdr.push_lib.manager;

import android.content.Context;
import com.disney.wdpro.commons.push.model.PushEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PushManagerImpl_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<PushEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public PushManagerImpl_Factory(Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<PushEnvironment> provider3) {
        this.contextProvider = provider;
        this.oAuthApiClientProvider = provider2;
        this.environmentProvider = provider3;
    }

    public static PushManagerImpl_Factory create(Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<PushEnvironment> provider3) {
        return new PushManagerImpl_Factory(provider, provider2, provider3);
    }

    public static PushManagerImpl newPushManagerImpl(Context context, OAuthApiClient oAuthApiClient, PushEnvironment pushEnvironment) {
        return new PushManagerImpl(context, oAuthApiClient, pushEnvironment);
    }

    public static PushManagerImpl provideInstance(Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<PushEnvironment> provider3) {
        return new PushManagerImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public PushManagerImpl get() {
        return provideInstance(this.contextProvider, this.oAuthApiClientProvider, this.environmentProvider);
    }
}
