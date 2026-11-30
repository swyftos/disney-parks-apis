package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.di;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory implements Factory<GoingAshoreInfoRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final DclOnBoardGoingAshoreInfoModule module;

    private DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory(DclOnBoardGoingAshoreInfoModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        this.module = module;
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public GoingAshoreInfoRepository get() {
        return provideGoingAshoreInfoRepository(this.module, this.contentDatabaseProvider.get());
    }

    public static DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory create(DclOnBoardGoingAshoreInfoModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        return new DclOnBoardGoingAshoreInfoModule_ProvideGoingAshoreInfoRepositoryFactory(module, contentDatabaseProvider);
    }

    public static GoingAshoreInfoRepository provideGoingAshoreInfoRepository(DclOnBoardGoingAshoreInfoModule instance, ContentDatabase contentDatabase) {
        return (GoingAshoreInfoRepository) Preconditions.checkNotNullFromProvides(instance.provideGoingAshoreInfoRepository(contentDatabase));
    }
}
