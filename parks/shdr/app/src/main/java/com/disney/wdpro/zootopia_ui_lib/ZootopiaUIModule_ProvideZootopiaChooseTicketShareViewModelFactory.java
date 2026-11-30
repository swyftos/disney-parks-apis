package com.disney.wdpro.zootopia_ui_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketSharedViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProvideZootopiaChooseTicketShareViewModelFactory implements Factory {
    private final Provider<ZootopiaChooseTicketSharedViewModel> modelProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProvideZootopiaChooseTicketShareViewModelFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaChooseTicketSharedViewModel> provider) {
        this.module = zootopiaUIModule;
        this.modelProvider = provider;
    }

    public static ZootopiaUIModule_ProvideZootopiaChooseTicketShareViewModelFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaChooseTicketSharedViewModel> provider) {
        return new ZootopiaUIModule_ProvideZootopiaChooseTicketShareViewModelFactory(zootopiaUIModule, provider);
    }

    public static ViewModel provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaChooseTicketSharedViewModel> provider) {
        return proxyProvideZootopiaChooseTicketShareViewModel(zootopiaUIModule, provider.get());
    }

    public static ViewModel proxyProvideZootopiaChooseTicketShareViewModel(ZootopiaUIModule zootopiaUIModule, ZootopiaChooseTicketSharedViewModel zootopiaChooseTicketSharedViewModel) {
        return (ViewModel) Preconditions.checkNotNull(zootopiaUIModule.provideZootopiaChooseTicketShareViewModel(zootopiaChooseTicketSharedViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
