package com.disney.wdpro.zootopia_ui_lib;

import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProviderZootopiaApiFactory implements Factory {
    private final Provider<ZootopiaApiImpl> apiProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProviderZootopiaApiFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaApiImpl> provider) {
        this.module = zootopiaUIModule;
        this.apiProvider = provider;
    }

    public static ZootopiaUIModule_ProviderZootopiaApiFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaApiImpl> provider) {
        return new ZootopiaUIModule_ProviderZootopiaApiFactory(zootopiaUIModule, provider);
    }

    public static ZootopiaApi provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaApiImpl> provider) {
        return proxyProviderZootopiaApi(zootopiaUIModule, provider.get());
    }

    public static ZootopiaApi proxyProviderZootopiaApi(ZootopiaUIModule zootopiaUIModule, ZootopiaApiImpl zootopiaApiImpl) {
        return (ZootopiaApi) Preconditions.checkNotNull(zootopiaUIModule.providerZootopiaApi(zootopiaApiImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ZootopiaApi get() {
        return provideInstance(this.module, this.apiProvider);
    }
}
