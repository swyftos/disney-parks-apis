package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.DebarkationInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DebarkationInfoViewModelFactory_Factory implements Factory<DebarkationInfoViewModelFactory> {
    private final Provider<DebarkationInfoRepository> repositoryProvider;

    private DebarkationInfoViewModelFactory_Factory(Provider<DebarkationInfoRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DebarkationInfoViewModelFactory m1260get() {
        return newInstance((DebarkationInfoRepository) this.repositoryProvider.get());
    }

    public static DebarkationInfoViewModelFactory_Factory create(Provider<DebarkationInfoRepository> repositoryProvider) {
        return new DebarkationInfoViewModelFactory_Factory(repositoryProvider);
    }

    public static DebarkationInfoViewModelFactory newInstance(DebarkationInfoRepository repository) {
        return new DebarkationInfoViewModelFactory(repository);
    }
}
