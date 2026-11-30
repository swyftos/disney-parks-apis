package com.disney.wdpro.smed_ui.ui.fragment;

import androidx.lifecycle.ViewModelProvider;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TCDialogFragment_MembersInjector implements MembersInjector {
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public TCDialogFragment_MembersInjector(Provider<ViewModelProvider.Factory> provider) {
        this.viewModelFactoryProvider = provider;
    }

    public static MembersInjector create(Provider<ViewModelProvider.Factory> provider) {
        return new TCDialogFragment_MembersInjector(provider);
    }

    public static void injectViewModelFactory(TCDialogFragment tCDialogFragment, ViewModelProvider.Factory factory) {
        tCDialogFragment.viewModelFactory = factory;
    }

    public void injectMembers(TCDialogFragment tCDialogFragment) {
        injectViewModelFactory(tCDialogFragment, this.viewModelFactoryProvider.get());
    }
}
