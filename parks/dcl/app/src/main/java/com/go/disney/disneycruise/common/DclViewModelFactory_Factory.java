package com.go.disney.disneycruise.common;

import androidx.lifecycle.ViewModel;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclViewModelFactory_Factory<VM extends ViewModel> implements Factory<DclViewModelFactory<VM>> {
    private final Provider<VM> viewModelLazyProvider;

    private DclViewModelFactory_Factory(Provider<VM> provider) {
        this.viewModelLazyProvider = provider;
    }

    @Override // javax.inject.Provider
    public DclViewModelFactory<VM> get() {
        return newInstance(DoubleCheck.lazy((Provider) this.viewModelLazyProvider));
    }

    public static <VM extends ViewModel> DclViewModelFactory_Factory<VM> create(Provider<VM> provider) {
        return new DclViewModelFactory_Factory<>(provider);
    }

    public static <VM extends ViewModel> DclViewModelFactory<VM> newInstance(Lazy<VM> lazy) {
        return new DclViewModelFactory<>(lazy);
    }
}
