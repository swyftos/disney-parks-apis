package com.disney.wdpro.zootopia_ui_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.zootopia_ui_lib.share.vm.ZootopiaShareViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProvideZootopiaShareViewModelFactory implements Factory {
    private final Provider<ZootopiaShareViewModel> modelProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProvideZootopiaShareViewModelFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaShareViewModel> provider) {
        this.module = zootopiaUIModule;
        this.modelProvider = provider;
    }

    public static ZootopiaUIModule_ProvideZootopiaShareViewModelFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaShareViewModel> provider) {
        return new ZootopiaUIModule_ProvideZootopiaShareViewModelFactory(zootopiaUIModule, provider);
    }

    public static ViewModel provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaShareViewModel> provider) {
        return proxyProvideZootopiaShareViewModel(zootopiaUIModule, provider.get());
    }

    public static ViewModel proxyProvideZootopiaShareViewModel(ZootopiaUIModule zootopiaUIModule, ZootopiaShareViewModel zootopiaShareViewModel) {
        return (ViewModel) Preconditions.checkNotNull(zootopiaUIModule.provideZootopiaShareViewModel(zootopiaShareViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
