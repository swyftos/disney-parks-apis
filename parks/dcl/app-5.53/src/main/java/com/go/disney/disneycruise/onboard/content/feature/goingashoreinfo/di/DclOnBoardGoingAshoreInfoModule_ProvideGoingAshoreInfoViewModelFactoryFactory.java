package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModelFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory implements Factory<GoingAshoreInfoViewModelFactory> {
    private final DclOnBoardGoingAshoreInfoModule module;
    private final Provider<GoingAshoreInfoRepository> repositoryProvider;

    private DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory(DclOnBoardGoingAshoreInfoModule module, Provider<GoingAshoreInfoRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GoingAshoreInfoViewModelFactory m1300get() {
        return provideGoingAshoreInfoViewModelFactory(this.module, (GoingAshoreInfoRepository) this.repositoryProvider.get());
    }

    public static DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory create(DclOnBoardGoingAshoreInfoModule module, Provider<GoingAshoreInfoRepository> repositoryProvider) {
        return new DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoViewModelFactoryFactory(module, repositoryProvider);
    }

    public static GoingAshoreInfoViewModelFactory provideGoingAshoreInfoViewModelFactory(DclOnBoardGoingAshoreInfoModule instance, GoingAshoreInfoRepository repository) {
        return (GoingAshoreInfoViewModelFactory) Preconditions.checkNotNullFromProvides(instance.provideGoingAshoreInfoViewModelFactory(repository));
    }
}
