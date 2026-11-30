package com.disney.wdpro.zootopia_ui_lib.entrance;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaEntranceHelperImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<ZootopiaEntryManager> entryManagerProvider;
    private final Provider<ZootopiaZidInfoManager> zidInfoManagerProvider;

    public ZootopiaEntranceHelperImpl_Factory(Provider<ZootopiaZidInfoManager> provider, Provider<AuthenticationManager> provider2, Provider<ZootopiaEntryManager> provider3) {
        this.zidInfoManagerProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.entryManagerProvider = provider3;
    }

    public static ZootopiaEntranceHelperImpl_Factory create(Provider<ZootopiaZidInfoManager> provider, Provider<AuthenticationManager> provider2, Provider<ZootopiaEntryManager> provider3) {
        return new ZootopiaEntranceHelperImpl_Factory(provider, provider2, provider3);
    }

    public static ZootopiaEntranceHelperImpl newZootopiaEntranceHelperImpl(ZootopiaZidInfoManager zootopiaZidInfoManager, AuthenticationManager authenticationManager, ZootopiaEntryManager zootopiaEntryManager) {
        return new ZootopiaEntranceHelperImpl(zootopiaZidInfoManager, authenticationManager, zootopiaEntryManager);
    }

    public static ZootopiaEntranceHelperImpl provideInstance(Provider<ZootopiaZidInfoManager> provider, Provider<AuthenticationManager> provider2, Provider<ZootopiaEntryManager> provider3) {
        return new ZootopiaEntranceHelperImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaEntranceHelperImpl get() {
        return provideInstance(this.zidInfoManagerProvider, this.authenticationManagerProvider, this.entryManagerProvider);
    }
}
