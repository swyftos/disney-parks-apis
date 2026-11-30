package com.go.disney.disneycruise.onboard.pin.di;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnboardPinViewModelFactory_Factory implements Factory<DclOnboardPinViewModelFactory> {
    private final Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider;

    private DclOnboardPinViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> provider) {
        this.creatorsProvider = provider;
    }

    @Override // javax.inject.Provider
    public DclOnboardPinViewModelFactory get() {
        return newInstance(this.creatorsProvider.get());
    }

    public static DclOnboardPinViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> provider) {
        return new DclOnboardPinViewModelFactory_Factory(provider);
    }

    public static DclOnboardPinViewModelFactory newInstance(Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> map) {
        return new DclOnboardPinViewModelFactory(map);
    }
}
