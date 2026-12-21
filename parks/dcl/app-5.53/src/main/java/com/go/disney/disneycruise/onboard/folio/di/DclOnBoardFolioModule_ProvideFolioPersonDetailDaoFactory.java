package com.go.disney.disneycruise.onboard.folio.di;

import com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioPersonDetailDaoFactory implements Factory<FolioPersonDetailDao> {
    private final DclOnBoardFolioModule module;
    private final Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider;

    private DclOnBoardFolioModule_ProvideFolioPersonDetailDaoFactory(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        this.module = module;
        this.onboardFolioDataBaseProvider = onboardFolioDataBaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioPersonDetailDao m1556get() {
        return provideFolioPersonDetailDao(this.module, (OnboardFolioDataBase) this.onboardFolioDataBaseProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideFolioPersonDetailDaoFactory create(DclOnBoardFolioModule module, Provider<OnboardFolioDataBase> onboardFolioDataBaseProvider) {
        return new DclOnBoardFolioModule_ProvideFolioPersonDetailDaoFactory(module, onboardFolioDataBaseProvider);
    }

    public static FolioPersonDetailDao provideFolioPersonDetailDao(DclOnBoardFolioModule instance, OnboardFolioDataBase onboardFolioDataBase) {
        return (FolioPersonDetailDao) Preconditions.checkNotNullFromProvides(instance.provideFolioPersonDetailDao(onboardFolioDataBase));
    }
}
