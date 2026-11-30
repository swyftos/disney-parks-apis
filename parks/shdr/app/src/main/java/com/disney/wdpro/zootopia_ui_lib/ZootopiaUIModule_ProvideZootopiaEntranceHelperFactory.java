package com.disney.wdpro.zootopia_ui_lib;

import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelper;
import com.disney.wdpro.zootopia_ui_lib.entrance.ZootopiaEntranceHelperImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProvideZootopiaEntranceHelperFactory implements Factory {
    private final Provider<ZootopiaEntranceHelperImpl> entranceHelperImplProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProvideZootopiaEntranceHelperFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaEntranceHelperImpl> provider) {
        this.module = zootopiaUIModule;
        this.entranceHelperImplProvider = provider;
    }

    public static ZootopiaUIModule_ProvideZootopiaEntranceHelperFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaEntranceHelperImpl> provider) {
        return new ZootopiaUIModule_ProvideZootopiaEntranceHelperFactory(zootopiaUIModule, provider);
    }

    public static ZootopiaEntranceHelper provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaEntranceHelperImpl> provider) {
        return proxyProvideZootopiaEntranceHelper(zootopiaUIModule, provider.get());
    }

    public static ZootopiaEntranceHelper proxyProvideZootopiaEntranceHelper(ZootopiaUIModule zootopiaUIModule, ZootopiaEntranceHelperImpl zootopiaEntranceHelperImpl) {
        return (ZootopiaEntranceHelper) Preconditions.checkNotNull(zootopiaUIModule.provideZootopiaEntranceHelper(zootopiaEntranceHelperImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ZootopiaEntranceHelper get() {
        return provideInstance(this.module, this.entranceHelperImplProvider);
    }
}
