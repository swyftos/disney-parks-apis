package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory implements Factory<GoingAshoreInfoViewModelFactory> {
    private final DclOnBoardGoingAshoreInfoModule module;
    private final Provider<GoingAshoreInfoRepository> repositoryProvider;

    private DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory(DclOnBoardGoingAshoreInfoModule module, Provider<GoingAshoreInfoRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public GoingAshoreInfoViewModelFactory get() {
        return provideGoingAshoreInfoViewModelFactory(this.module, this.repositoryProvider.get());
    }

    public static DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory create(DclOnBoardGoingAshoreInfoModule module, Provider<GoingAshoreInfoRepository> repositoryProvider) {
        return new DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory(module, repositoryProvider);
    }

    public static GoingAshoreInfoViewModelFactory provideGoingAshoreInfoViewModelFactory(DclOnBoardGoingAshoreInfoModule instance, GoingAshoreInfoRepository repository) {
        return (GoingAshoreInfoViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideGoingAshoreInfoViewModelFactory(repository));
    }
}
