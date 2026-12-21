package com.go.disney.disneycruise.onboard.content.feature.privacylegal.di;

import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory implements Factory<PrivacyLegalViewModelFactory> {
    private final DclOnBoardPrivacyLegalModule module;
    private final Provider<PrivacyLegalRepository> repositoryProvider;

    private DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory(DclOnBoardPrivacyLegalModule module, Provider<PrivacyLegalRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PrivacyLegalViewModelFactory m1310get() {
        return providePrivacyLegalViewModelFactory(this.module, (PrivacyLegalRepository) this.repositoryProvider.get());
    }

    public static DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory create(DclOnBoardPrivacyLegalModule module, Provider<PrivacyLegalRepository> repositoryProvider) {
        return new DclOnBoardPrivacyLegalModule_ProvidePrivacyLegalViewModelFactoryFactory(module, repositoryProvider);
    }

    public static PrivacyLegalViewModelFactory providePrivacyLegalViewModelFactory(DclOnBoardPrivacyLegalModule instance, PrivacyLegalRepository repository) {
        return (PrivacyLegalViewModelFactory) Preconditions.checkNotNullFromProvides(instance.providePrivacyLegalViewModelFactory(repository));
    }
}
