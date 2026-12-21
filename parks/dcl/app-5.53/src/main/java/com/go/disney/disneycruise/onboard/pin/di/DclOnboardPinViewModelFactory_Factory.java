package com.go.disney.disneycruise.onboard.pin.di;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnboardPinViewModelFactory_Factory implements Factory<DclOnboardPinViewModelFactory> {
    private final Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider;

    private DclOnboardPinViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> provider) {
        this.creatorsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclOnboardPinViewModelFactory m1613get() {
        return newInstance((Map) this.creatorsProvider.get());
    }

    public static DclOnboardPinViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> provider) {
        return new DclOnboardPinViewModelFactory_Factory(provider);
    }

    public static DclOnboardPinViewModelFactory newInstance(Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> map) {
        return new DclOnboardPinViewModelFactory(map);
    }
}
