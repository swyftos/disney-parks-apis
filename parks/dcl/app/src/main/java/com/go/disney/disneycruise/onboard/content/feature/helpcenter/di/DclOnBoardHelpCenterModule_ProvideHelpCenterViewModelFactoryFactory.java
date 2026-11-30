package com.go.disney.disneycruise.onboard.content.feature.helpcenter.di;

import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.HelpCenterRepository;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.viewmodel.HelpCenterViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory implements Factory<HelpCenterViewModelFactory> {
    private final DclOnBoardHelpCenterModule module;
    private final Provider<HelpCenterRepository> repositoryProvider;

    private DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory(DclOnBoardHelpCenterModule module, Provider<HelpCenterRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public HelpCenterViewModelFactory get() {
        return provideHelpCenterViewModelFactory(this.module, this.repositoryProvider.get());
    }

    public static DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory create(DclOnBoardHelpCenterModule module, Provider<HelpCenterRepository> repositoryProvider) {
        return new DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory(module, repositoryProvider);
    }

    public static HelpCenterViewModelFactory provideHelpCenterViewModelFactory(DclOnBoardHelpCenterModule instance, HelpCenterRepository repository) {
        return (HelpCenterViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideHelpCenterViewModelFactory(repository));
    }
}
