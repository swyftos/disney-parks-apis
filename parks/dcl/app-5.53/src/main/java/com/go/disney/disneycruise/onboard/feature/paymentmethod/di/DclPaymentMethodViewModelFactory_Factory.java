package com.go.disney.disneycruise.onboard.feature.paymentmethod.di;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentMethodViewModelFactory_Factory implements Factory<DclPaymentMethodViewModelFactory> {
    private final Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider;

    private DclPaymentMethodViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        this.creatorsProvider = creatorsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclPaymentMethodViewModelFactory m1463get() {
        return newInstance((Map) this.creatorsProvider.get());
    }

    public static DclPaymentMethodViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        return new DclPaymentMethodViewModelFactory_Factory(creatorsProvider);
    }

    public static DclPaymentMethodViewModelFactory newInstance(Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> creators) {
        return new DclPaymentMethodViewModelFactory(creators);
    }
}
