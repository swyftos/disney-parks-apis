package com.go.disney.disneycruise.onboard.folio.di;

import com.go.disney.disneycruise.onboard.folio.data.local.FolioContentDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioContentDaoFactory implements Factory<FolioContentDao> {
    private final DclOnBoardFolioModule module;
    private final Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider;

    private DclOnBoardFolioModule_ProvideFolioContentDaoFactory(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        this.module = module;
        this.onboardFolioDataBaseProvider = onboardFolioDataBaseProvider;
    }

    @Override // javax.inject.Provider
    public FolioContentDao get() {
        return provideFolioContentDao(this.module, this.onboardFolioDataBaseProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioContentDaoFactory create(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        return new DclOnBoardFolioModule_ProvideFolioContentDaoFactory(module, onboardFolioDataBaseProvider);
    }

    public static FolioContentDao provideFolioContentDao(DclOnBoardFolioModule instance, OnboardFolioDataBase onboardFolioDataBase) {
        return (FolioContentDao) Preconditions.checkNotNullFromProvides(instance.provideFolioContentDao(onboardFolioDataBase));
    }
}
