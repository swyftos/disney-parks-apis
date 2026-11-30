package com.disney.wdpro.zootopia_ui_lib;

import com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApi;
import com.disney.wdpro.zootopia_ui_lib.http.mailbox.ZootopiaMailboxApiImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProviderZootopiaMailBoxApiFactory implements Factory {
    private final Provider<ZootopiaMailboxApiImpl> apiProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProviderZootopiaMailBoxApiFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaMailboxApiImpl> provider) {
        this.module = zootopiaUIModule;
        this.apiProvider = provider;
    }

    public static ZootopiaUIModule_ProviderZootopiaMailBoxApiFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaMailboxApiImpl> provider) {
        return new ZootopiaUIModule_ProviderZootopiaMailBoxApiFactory(zootopiaUIModule, provider);
    }

    public static ZootopiaMailboxApi provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaMailboxApiImpl> provider) {
        return proxyProviderZootopiaMailBoxApi(zootopiaUIModule, provider.get());
    }

    public static ZootopiaMailboxApi proxyProviderZootopiaMailBoxApi(ZootopiaUIModule zootopiaUIModule, ZootopiaMailboxApiImpl zootopiaMailboxApiImpl) {
        return (ZootopiaMailboxApi) Preconditions.checkNotNull(zootopiaUIModule.providerZootopiaMailBoxApi(zootopiaMailboxApiImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ZootopiaMailboxApi get() {
        return provideInstance(this.module, this.apiProvider);
    }
}
