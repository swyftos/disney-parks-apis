package com.disney.wdpro.shdr_binding_lib.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class BindingUIModule_ProvidePartyConfirmViewModelFactory implements Factory {
    private final Provider<ScanViewModel> modelProvider;
    private final BindingUIModule module;

    public BindingUIModule_ProvidePartyConfirmViewModelFactory(BindingUIModule bindingUIModule, Provider<ScanViewModel> provider) {
        this.module = bindingUIModule;
        this.modelProvider = provider;
    }

    public static BindingUIModule_ProvidePartyConfirmViewModelFactory create(BindingUIModule bindingUIModule, Provider<ScanViewModel> provider) {
        return new BindingUIModule_ProvidePartyConfirmViewModelFactory(bindingUIModule, provider);
    }

    public static ViewModel provideInstance(BindingUIModule bindingUIModule, Provider<ScanViewModel> provider) {
        return proxyProvidePartyConfirmViewModel(bindingUIModule, provider.get());
    }

    public static ViewModel proxyProvidePartyConfirmViewModel(BindingUIModule bindingUIModule, ScanViewModel scanViewModel) {
        return (ViewModel) Preconditions.checkNotNull(bindingUIModule.providePartyConfirmViewModel(scanViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
