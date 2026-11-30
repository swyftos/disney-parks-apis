package com.disney.wdpro.commons.viewmodels;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewModelFactory_Factory implements Factory {
    private final Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> providersProvider;

    public ViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> provider) {
        this.providersProvider = provider;
    }

    public static ViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> provider) {
        return new ViewModelFactory_Factory(provider);
    }

    public static ViewModelFactory newViewModelFactory(Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>> map) {
        return new ViewModelFactory(map);
    }

    public static ViewModelFactory provideInstance(Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> provider) {
        return new ViewModelFactory(provider.get());
    }

    @Override // javax.inject.Provider
    public ViewModelFactory get() {
        return provideInstance(this.providersProvider);
    }
}
