package com.disney.wdpro.commons.viewmodels;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ViewModelFactory_Factory implements Factory<ViewModelFactory> {
    private final Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> providersProvider;

    public ViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> provider) {
        this.providersProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewModelFactory m467get() {
        return provideInstance(this.providersProvider);
    }

    public static ViewModelFactory provideInstance(Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> provider) {
        return new ViewModelFactory((Map) provider.get());
    }

    public static ViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>>> provider) {
        return new ViewModelFactory_Factory(provider);
    }

    public static ViewModelFactory newViewModelFactory(Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>> map) {
        return new ViewModelFactory(map);
    }
}
