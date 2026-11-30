package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory implements Factory<ShipTipsRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final DclOnBoardShipTipsModule module;

    private DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory(DclOnBoardShipTipsModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        this.module = module;
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public ShipTipsRepository get() {
        return provideShipTipsRepository(this.module, this.contentDatabaseProvider.get());
    }

    public static DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory create(DclOnBoardShipTipsModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        return new DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory(module, contentDatabaseProvider);
    }

    public static ShipTipsRepository provideShipTipsRepository(DclOnBoardShipTipsModule instance, ContentDatabase contentDatabase) {
        return (ShipTipsRepository) Preconditions.checkNotNullFromProvides(instance.provideShipTipsRepository(contentDatabase));
    }
}
