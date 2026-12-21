package com.go.disney.disneycruise.common;

import androidx.lifecycle.ViewModel;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclViewModelFactory_Factory<VM extends ViewModel> implements Factory<DclViewModelFactory<VM>> {
    private final Provider<VM> viewModelLazyProvider;

    private DclViewModelFactory_Factory(Provider<VM> provider) {
        this.viewModelLazyProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclViewModelFactory<VM> m850get() {
        return newInstance(DoubleCheck.lazy(this.viewModelLazyProvider));
    }

    public static <VM extends ViewModel> DclViewModelFactory_Factory<VM> create(Provider<VM> provider) {
        return new DclViewModelFactory_Factory<>(provider);
    }

    public static <VM extends ViewModel> DclViewModelFactory<VM> newInstance(Lazy<VM> lazy) {
        return new DclViewModelFactory<>(lazy);
    }
}
