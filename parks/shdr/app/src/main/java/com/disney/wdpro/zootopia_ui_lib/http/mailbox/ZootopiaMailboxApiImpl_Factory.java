package com.disney.wdpro.zootopia_ui_lib.http.mailbox;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaMailboxApiImpl_Factory implements Factory {
    private final Provider<ZootopiaEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public ZootopiaMailboxApiImpl_Factory(Provider<OAuthApiClient> provider, Provider<ZootopiaEnvironment> provider2) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
    }

    public static ZootopiaMailboxApiImpl_Factory create(Provider<OAuthApiClient> provider, Provider<ZootopiaEnvironment> provider2) {
        return new ZootopiaMailboxApiImpl_Factory(provider, provider2);
    }

    public static ZootopiaMailboxApiImpl newZootopiaMailboxApiImpl(OAuthApiClient oAuthApiClient, ZootopiaEnvironment zootopiaEnvironment) {
        return new ZootopiaMailboxApiImpl(oAuthApiClient, zootopiaEnvironment);
    }

    public static ZootopiaMailboxApiImpl provideInstance(Provider<OAuthApiClient> provider, Provider<ZootopiaEnvironment> provider2) {
        return new ZootopiaMailboxApiImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaMailboxApiImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider);
    }
}
