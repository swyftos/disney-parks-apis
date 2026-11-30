package com.disney.wdpro.zootopia_ui_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.zootopia_ui_lib.ticketlist.vm.ZootopiaChooseTicketViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaUIModule_ProvideZootopiaChooseTicketViewModelFactory implements Factory {
    private final Provider<ZootopiaChooseTicketViewModel> modelProvider;
    private final ZootopiaUIModule module;

    public ZootopiaUIModule_ProvideZootopiaChooseTicketViewModelFactory(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaChooseTicketViewModel> provider) {
        this.module = zootopiaUIModule;
        this.modelProvider = provider;
    }

    public static ZootopiaUIModule_ProvideZootopiaChooseTicketViewModelFactory create(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaChooseTicketViewModel> provider) {
        return new ZootopiaUIModule_ProvideZootopiaChooseTicketViewModelFactory(zootopiaUIModule, provider);
    }

    public static ViewModel provideInstance(ZootopiaUIModule zootopiaUIModule, Provider<ZootopiaChooseTicketViewModel> provider) {
        return proxyProvideZootopiaChooseTicketViewModel(zootopiaUIModule, provider.get());
    }

    public static ViewModel proxyProvideZootopiaChooseTicketViewModel(ZootopiaUIModule zootopiaUIModule, ZootopiaChooseTicketViewModel zootopiaChooseTicketViewModel) {
        return (ViewModel) Preconditions.checkNotNull(zootopiaUIModule.provideZootopiaChooseTicketViewModel(zootopiaChooseTicketViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
