package com.disney.wdpro.zootopia_ui_lib;

import com.disney.wdpro.zootopia_ui_lib.http.task.ZootopiaTaskApi;
import com.disney.wdpro.zootopia_ui_lib.http.task.ZootopiaTaskApiImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProviderZootopiaTaskApiFactory implements Factory {
    private final Provider<ZootopiaTaskApiImpl> apiProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProviderZootopiaTaskApiFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaTaskApiImpl> provider) {
        this.module = zootopiaUIModule;
        this.apiProvider = provider;
    }

    public static ZootopiaUIModule_ProviderZootopiaTaskApiFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaTaskApiImpl> provider) {
        return new ZootopiaUIModule_ProviderZootopiaTaskApiFactory(zootopiaUIModule, provider);
    }

    public static ZootopiaTaskApi provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaTaskApiImpl> provider) {
        return proxyProviderZootopiaTaskApi(zootopiaUIModule, provider.get());
    }

    public static ZootopiaTaskApi proxyProviderZootopiaTaskApi(ZootopiaUIModule zootopiaUIModule, ZootopiaTaskApiImpl zootopiaTaskApiImpl) {
        return (ZootopiaTaskApi) Preconditions.checkNotNull(zootopiaUIModule.providerZootopiaTaskApi(zootopiaTaskApiImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ZootopiaTaskApi get() {
        return provideInstance(this.module, this.apiProvider);
    }
}
