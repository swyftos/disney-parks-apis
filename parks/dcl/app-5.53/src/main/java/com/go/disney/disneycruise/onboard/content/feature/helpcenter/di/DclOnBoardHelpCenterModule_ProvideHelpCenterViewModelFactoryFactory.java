package com.go.disney.disneycruise.onboard.content.feature.helpcenter.di;

import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.HelpCenterRepository;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.viewmodel.HelpCenterViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory implements Factory<HelpCenterViewModelFactory> {
    private final DclOnBoardHelpCenterModule module;
    private final Provider<HelpCenterRepository> repositoryProvider;

    private DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory(DclOnBoardHelpCenterModule module, Provider<HelpCenterRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HelpCenterViewModelFactory m1307get() {
        return provideHelpCenterViewModelFactory(this.module, (HelpCenterRepository) this.repositoryProvider.get());
    }

    public static DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory create(DclOnBoardHelpCenterModule module, Provider<HelpCenterRepository> repositoryProvider) {
        return new DclOnBoardHelpCenterModule_ProvideHelpCenterViewModelFactoryFactory(module, repositoryProvider);
    }

    public static HelpCenterViewModelFactory provideHelpCenterViewModelFactory(DclOnBoardHelpCenterModule instance, HelpCenterRepository repository) {
        return (HelpCenterViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideHelpCenterViewModelFactory(repository));
    }
}
