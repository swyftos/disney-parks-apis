package com.disney.wdpro.zootopia_ui_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProvideZootopiaMailboxViewModelFactory implements Factory {
    private final Provider<ZootopiaMailBoxViewModel> modelProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProvideZootopiaMailboxViewModelFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaMailBoxViewModel> provider) {
        this.module = zootopiaUIModule;
        this.modelProvider = provider;
    }

    public static ZootopiaUIModule_ProvideZootopiaMailboxViewModelFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaMailBoxViewModel> provider) {
        return new ZootopiaUIModule_ProvideZootopiaMailboxViewModelFactory(zootopiaUIModule, provider);
    }

    public static ViewModel provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaMailBoxViewModel> provider) {
        return proxyProvideZootopiaMailboxViewModel(zootopiaUIModule, provider.get());
    }

    public static ViewModel proxyProvideZootopiaMailboxViewModel(ZootopiaUIModule zootopiaUIModule, ZootopiaMailBoxViewModel zootopiaMailBoxViewModel) {
        return (ViewModel) Preconditions.checkNotNull(zootopiaUIModule.provideZootopiaMailboxViewModel(zootopiaMailBoxViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
