package com.disney.wdpro.tangram.config.manger;

import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class RemoteTangramMangerImpl_Factory implements Factory {
    private final Provider<RemoteTangramApiClient> apiClientProvider;

    public RemoteTangramMangerImpl_Factory(Provider<RemoteTangramApiClient> provider) {
        this.apiClientProvider = provider;
    }

    public static RemoteTangramMangerImpl_Factory create(Provider<RemoteTangramApiClient> provider) {
        return new RemoteTangramMangerImpl_Factory(provider);
    }

    public static RemoteTangramMangerImpl newRemoteTangramMangerImpl(RemoteTangramApiClient remoteTangramApiClient) {
        return new RemoteTangramMangerImpl(remoteTangramApiClient);
    }

    public static RemoteTangramMangerImpl provideInstance(Provider<RemoteTangramApiClient> provider) {
        return new RemoteTangramMangerImpl(provider.get());
    }

    @Override // javax.inject.Provider
    public RemoteTangramMangerImpl get() {
        return provideInstance(this.apiClientProvider);
    }
}
