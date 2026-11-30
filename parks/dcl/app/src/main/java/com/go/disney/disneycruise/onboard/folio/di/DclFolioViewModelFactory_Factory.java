package com.go.disney.disneycruise.onboard.folio.di;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DclFolioViewModelFactory_Factory implements Factory<DclFolioViewModelFactory> {
    private final Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider;

    private DclFolioViewModelFactory_Factory(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        this.creatorsProvider = creatorsProvider;
    }

    @Override // javax.inject.Provider
    public DclFolioViewModelFactory get() {
        return newInstance(this.creatorsProvider.get());
    }

    public static DclFolioViewModelFactory_Factory create(Provider<Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>>> creatorsProvider) {
        return new DclFolioViewModelFactory_Factory(creatorsProvider);
    }

    public static DclFolioViewModelFactory newInstance(Map<Class<? extends ViewModel>, javax.inject.Provider<ViewModel>> creators) {
        return new DclFolioViewModelFactory(creators);
    }
}
