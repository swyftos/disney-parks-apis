package com.go.disney.disneycruise.onboard.feature.paymentmethod.di;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentMethodViewModelFactory_Factory implements Factory<DclPaymentMethodViewModelFactory> {
    private final Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider;

    private DclPaymentMethodViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        this.creatorsProvider = creatorsProvider;
    }

    @Override // javax.inject.Provider
    public DclPaymentMethodViewModelFactory get() {
        return newInstance(this.creatorsProvider.get());
    }

    public static DclPaymentMethodViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        return new DclPaymentMethodViewModelFactory_Factory(creatorsProvider);
    }

    public static DclPaymentMethodViewModelFactory newInstance(Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> creators) {
        return new DclPaymentMethodViewModelFactory(creators);
    }
}
