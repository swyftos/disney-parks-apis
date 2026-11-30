package com.go.disney.disneycruise.onboard.folio.di;

import com.go.disney.disneycruise.onboard.folio.data.local.FolioOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioOrderDaoFactory implements Factory<FolioOrderDao> {
    private final DclOnBoardFolioModule module;
    private final Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider;

    private DclOnBoardFolioModule_ProvideFolioOrderDaoFactory(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        this.module = module;
        this.onboardFolioDataBaseProvider = onboardFolioDataBaseProvider;
    }

    @Override // javax.inject.Provider
    public FolioOrderDao get() {
        return provideFolioOrderDao(this.module, this.onboardFolioDataBaseProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioOrderDaoFactory create(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        return new DclOnBoardFolioModule_ProvideFolioOrderDaoFactory(module, onboardFolioDataBaseProvider);
    }

    public static FolioOrderDao provideFolioOrderDao(DclOnBoardFolioModule instance, OnboardFolioDataBase onboardFolioDataBase) {
        return (FolioOrderDao) Preconditions.checkNotNullFromProvides(instance.provideFolioOrderDao(onboardFolioDataBase));
    }
}
