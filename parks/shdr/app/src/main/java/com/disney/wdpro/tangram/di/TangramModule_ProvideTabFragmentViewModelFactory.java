package com.disney.wdpro.tangram.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TangramModule_ProvideTabFragmentViewModelFactory implements Factory {
    private final TangramModule module;
    private final Provider<TangramDataRepository> repositoryProvider;

    public TangramModule_ProvideTabFragmentViewModelFactory(TangramModule tangramModule, Provider<TangramDataRepository> provider) {
        this.module = tangramModule;
        this.repositoryProvider = provider;
    }

    public static TangramModule_ProvideTabFragmentViewModelFactory create(TangramModule tangramModule, Provider<TangramDataRepository> provider) {
        return new TangramModule_ProvideTabFragmentViewModelFactory(tangramModule, provider);
    }

    public static ViewModel provideInstance(TangramModule tangramModule, Provider<TangramDataRepository> provider) {
        return proxyProvideTabFragmentViewModel(tangramModule, provider.get());
    }

    public static ViewModel proxyProvideTabFragmentViewModel(TangramModule tangramModule, TangramDataRepository tangramDataRepository) {
        return (ViewModel) Preconditions.checkNotNull(tangramModule.provideTabFragmentViewModel(tangramDataRepository), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.repositoryProvider);
    }
}
