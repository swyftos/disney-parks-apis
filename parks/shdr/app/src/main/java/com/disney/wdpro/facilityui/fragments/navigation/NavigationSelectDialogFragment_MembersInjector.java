package com.disney.wdpro.facilityui.fragments.navigation;

import androidx.lifecycle.ViewModelProvider;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NavigationSelectDialogFragment_MembersInjector implements MembersInjector {
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public NavigationSelectDialogFragment_MembersInjector(Provider<ViewModelProvider.Factory> provider) {
        this.viewModelFactoryProvider = provider;
    }

    public static MembersInjector create(Provider<ViewModelProvider.Factory> provider) {
        return new NavigationSelectDialogFragment_MembersInjector(provider);
    }

    public static void injectViewModelFactory(NavigationSelectDialogFragment navigationSelectDialogFragment, ViewModelProvider.Factory factory) {
        navigationSelectDialogFragment.viewModelFactory = factory;
    }

    public void injectMembers(NavigationSelectDialogFragment navigationSelectDialogFragment) {
        injectViewModelFactory(navigationSelectDialogFragment, this.viewModelFactoryProvider.get());
    }
}
