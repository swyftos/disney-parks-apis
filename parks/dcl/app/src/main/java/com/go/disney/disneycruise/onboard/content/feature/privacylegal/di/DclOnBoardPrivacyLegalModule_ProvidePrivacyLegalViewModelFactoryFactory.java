package com.go.disney.disneycruise.onboard.content.feature.privacylegal.di;

import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory implements Factory<PrivacyLegalViewModelFactory> {
    private final DclOnBoardPrivacyLegalModule module;
    private final Provider<PrivacyLegalRepository> repositoryProvider;

    private DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory(DclOnBoardPrivacyLegalModule module, Provider<PrivacyLegalRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public PrivacyLegalViewModelFactory get() {
        return providePrivacyLegalViewModelFactory(this.module, this.repositoryProvider.get());
    }

    public static DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory create(DclOnBoardPrivacyLegalModule module, Provider<PrivacyLegalRepository> repositoryProvider) {
        return new DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory(module, repositoryProvider);
    }

    public static PrivacyLegalViewModelFactory providePrivacyLegalViewModelFactory(DclOnBoardPrivacyLegalModule instance, PrivacyLegalRepository repository) {
        return (PrivacyLegalViewModelFactory) Preconditions.checkNotNullFromProvides(instance.providePrivacyLegalViewModelFactory(repository));
    }
}
