package com.disney.wdpro.zootopia_ui_lib.http.task;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaTaskApiImpl_Factory implements Factory {
    private final Provider<ZootopiaEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public ZootopiaTaskApiImpl_Factory(Provider<OAuthApiClient> provider, Provider<ZootopiaEnvironment> provider2) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static ZootopiaTaskApiImpl_Factory create(Provider<OAuthApiClient> provider, Provider<ZootopiaEnvironment> provider2) {
        return new ZootopiaTaskApiImpl_Factory(provider, provider2);
    }

    public static ZootopiaTaskApiImpl newZootopiaTaskApiImpl(OAuthApiClient oAuthApiClient, ZootopiaEnvironment zootopiaEnvironment) {
        return new ZootopiaTaskApiImpl(oAuthApiClient, zootopiaEnvironment);
    }

    public static ZootopiaTaskApiImpl provideInstance(Provider<OAuthApiClient> provider, Provider<ZootopiaEnvironment> provider2) {
        return new ZootopiaTaskApiImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaTaskApiImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider);
    }
}
