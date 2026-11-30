package com.disney.wdpro.myplanrevamp.fragments;

import androidx.lifecycle.ViewModelProvider;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateFilterFragment_MembersInjector implements MembersInjector {
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<ViewModelProvider.Factory> viewModelFactoryProvider;

    public TemplateFilterFragment_MembersInjector(Provider<StickyEventBus> provider, Provider<ViewModelProvider.Factory> provider2) {
        this.eventBusProvider = provider;
        this.viewModelFactoryProvider = provider2;
    }

    public static MembersInjector create(Provider<StickyEventBus> provider, Provider<ViewModelProvider.Factory> provider2) {
        return new TemplateFilterFragment_MembersInjector(provider, provider2);
    }

    public static void injectEventBus(TemplateFilterFragment templateFilterFragment, StickyEventBus stickyEventBus) {
        templateFilterFragment.eventBus = stickyEventBus;
    }

    public static void injectViewModelFactory(TemplateFilterFragment templateFilterFragment, ViewModelProvider.Factory factory) {
        templateFilterFragment.viewModelFactory = factory;
    }

    public void injectMembers(TemplateFilterFragment templateFilterFragment) {
        injectEventBus(templateFilterFragment, this.eventBusProvider.get());
        injectViewModelFactory(templateFilterFragment, this.viewModelFactoryProvider.get());
    }
}
