package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMagicBandViewModelFactory_Factory implements Factory<AtHomeMagicBandViewModelFactory> {
    private final Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider;

    private AtHomeMagicBandViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        this.creatorsProvider = creatorsProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeMagicBandViewModelFactory get() {
        return newInstance(this.creatorsProvider.get());
    }

    public static AtHomeMagicBandViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        return new AtHomeMagicBandViewModelFactory_Factory(creatorsProvider);
    }

    public static AtHomeMagicBandViewModelFactory newInstance(Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> creators) {
        return new AtHomeMagicBandViewModelFactory(creators);
    }
}
