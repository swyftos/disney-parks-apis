package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory implements Factory<GoingAshoreInfoRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final DclOnBoardGoingAshoreInfoModule module;

    private DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory(DclOnBoardGoingAshoreInfoModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        this.module = module;
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GoingAshoreInfoRepository m1299get() {
        return provideGoingAshoreInfoRepository(this.module, (ContentDatabase) this.contentDatabaseProvider.get());
    }

    public static DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory create(DclOnBoardGoingAshoreInfoModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        return new DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory(module, contentDatabaseProvider);
    }

    public static GoingAshoreInfoRepository provideGoingAshoreInfoRepository(DclOnBoardGoingAshoreInfoModule instance, ContentDatabase contentDatabase) {
        return (GoingAshoreInfoRepository) Preconditions.checkNotNullFromProvides(instance.provideGoingAshoreInfoRepository(contentDatabase));
    }
}
