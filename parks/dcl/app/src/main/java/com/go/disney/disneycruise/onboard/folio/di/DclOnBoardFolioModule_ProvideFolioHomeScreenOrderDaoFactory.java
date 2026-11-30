package com.go.disney.disneycruise.onboard.folio.di;

import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioHomeScreenOrderDaoFactory implements Factory<FolioHomeScreenOrderDao> {
    private final DclOnBoardFolioModule module;
    private final Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider;

    private DclOnBoardFolioModule_ProvideFolioHomeScreenOrderDaoFactory(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        this.module = module;
        this.onboardFolioDataBaseProvider = onboardFolioDataBaseProvider;
    }

    @Override // javax.inject.Provider
    public FolioHomeScreenOrderDao get() {
        return provideFolioHomeScreenOrderDao(this.module, this.onboardFolioDataBaseProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioHomeScreenOrderDaoFactory create(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        return new DclOnBoardFolioModule_ProvideFolioHomeScreenOrderDaoFactory(module, onboardFolioDataBaseProvider);
    }

    public static FolioHomeScreenOrderDao provideFolioHomeScreenOrderDao(DclOnBoardFolioModule instance, OnboardFolioDataBase onboardFolioDataBase) {
        return (FolioHomeScreenOrderDao) Preconditions.checkNotNullFromProvides(instance.provideFolioHomeScreenOrderDao(onboardFolioDataBase));
    }
}
