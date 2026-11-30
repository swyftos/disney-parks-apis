package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.DebarkationInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DebarkationInfoViewModelFactory_Factory implements Factory<DebarkationInfoViewModelFactory> {
    private final Provider<DebarkationInfoRepository> repositoryProvider;

    private DebarkationInfoViewModelFactory_Factory(Provider<DebarkationInfoRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public DebarkationInfoViewModelFactory get() {
        return newInstance(this.repositoryProvider.get());
    }

    public static DebarkationInfoViewModelFactory_Factory create(Provider<DebarkationInfoRepository> repositoryProvider) {
        return new DebarkationInfoViewModelFactory_Factory(repositoryProvider);
    }

    public static DebarkationInfoViewModelFactory newInstance(DebarkationInfoRepository repository) {
        return new DebarkationInfoViewModelFactory(repository);
    }
}
