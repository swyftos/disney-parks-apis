package com.go.disney.disneycruise.onboard.folio.di;

import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioHomeScreenDataDaoFactory implements Factory<FolioHomeScreenDataDao> {
    private final DclOnBoardFolioModule module;
    private final Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider;

    private DclOnBoardFolioModule_ProvideFolioHomeScreenDataDaoFactory(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        this.module = module;
        this.onboardFolioDataBaseProvider = onboardFolioDataBaseProvider;
    }

    @Override // javax.inject.Provider
    public FolioHomeScreenDataDao get() {
        return provideFolioHomeScreenDataDao(this.module, this.onboardFolioDataBaseProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioHomeScreenDataDaoFactory create(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        return new DclOnBoardFolioModule_ProvideFolioHomeScreenDataDaoFactory(module, onboardFolioDataBaseProvider);
    }

    public static FolioHomeScreenDataDao provideFolioHomeScreenDataDao(DclOnBoardFolioModule instance, OnboardFolioDataBase onboardFolioDataBase) {
        return (FolioHomeScreenDataDao) Preconditions.checkNotNullFromProvides(instance.provideFolioHomeScreenDataDao(onboardFolioDataBase));
    }
}
