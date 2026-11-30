package com.go.disney.disneycruise.onboard.folio.di;

import com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioPaymentListDaoFactory implements Factory<FolioPaymentListDao> {
    private final DclOnBoardFolioModule module;
    private final Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider;

    private DclOnBoardFolioModule_ProvideFolioPaymentListDaoFactory(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        this.module = module;
        this.onboardFolioDataBaseProvider = onboardFolioDataBaseProvider;
    }

    @Override // javax.inject.Provider
    public FolioPaymentListDao get() {
        return provideFolioPaymentListDao(this.module, this.onboardFolioDataBaseProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioPaymentListDaoFactory create(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        return new DclOnBoardFolioModule_ProvideFolioPaymentListDaoFactory(module, onboardFolioDataBaseProvider);
    }

    public static FolioPaymentListDao provideFolioPaymentListDao(DclOnBoardFolioModule instance, OnboardFolioDataBase onboardFolioDataBase) {
        return (FolioPaymentListDao) Preconditions.checkNotNullFromProvides(instance.provideFolioPaymentListDao(onboardFolioDataBase));
    }
}
