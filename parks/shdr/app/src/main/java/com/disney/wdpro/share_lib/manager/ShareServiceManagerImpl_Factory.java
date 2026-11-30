package com.disney.wdpro.share_lib.manager;

import android.content.Context;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.share_lib.ShareEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ShareServiceManagerImpl_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<ShareEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;

    public ShareServiceManagerImpl_Factory(Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<ShareEnvironment> provider3) {
        this.contextProvider = provider;
        this.httpApiClientProvider = provider2;
        this.environmentProvider = provider3;
    }

    public static ShareServiceManagerImpl_Factory create(Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<ShareEnvironment> provider3) {
        return new ShareServiceManagerImpl_Factory(provider, provider2, provider3);
    }

    public static ShareServiceManagerImpl newShareServiceManagerImpl(Context context, OAuthApiClient oAuthApiClient, ShareEnvironment shareEnvironment) {
        return new ShareServiceManagerImpl(context, oAuthApiClient, shareEnvironment);
    }

    public static ShareServiceManagerImpl provideInstance(Provider<Context> provider, Provider<OAuthApiClient> provider2, Provider<ShareEnvironment> provider3) {
        return new ShareServiceManagerImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public ShareServiceManagerImpl get() {
        return provideInstance(this.contextProvider, this.httpApiClientProvider, this.environmentProvider);
    }
}
