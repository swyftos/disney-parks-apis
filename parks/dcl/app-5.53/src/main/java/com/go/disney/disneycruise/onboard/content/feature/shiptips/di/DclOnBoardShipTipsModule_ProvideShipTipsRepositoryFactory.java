package com.go.disney.disneycruise.onboard.content.feature.shiptips.di;

import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory implements Factory<ShipTipsRepository> {
    private final Provider<ContentDatabase> contentDatabaseProvider;
    private final DclOnBoardShipTipsModule module;

    private DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory(DclOnBoardShipTipsModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        this.module = module;
        this.contentDatabaseProvider = contentDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipTipsRepository m1314get() {
        return provideShipTipsRepository(this.module, (ContentDatabase) this.contentDatabaseProvider.get());
    }

    public static DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory create(DclOnBoardShipTipsModule module, Provider<ContentDatabase> contentDatabaseProvider) {
        return new DclOnBoardShipTipsModule_ProvideShipTipsRepositoryFactory(module, contentDatabaseProvider);
    }

    public static ShipTipsRepository provideShipTipsRepository(DclOnBoardShipTipsModule instance, ContentDatabase contentDatabase) {
        return (ShipTipsRepository) Preconditions.checkNotNullFromProvides(instance.provideShipTipsRepository(contentDatabase));
    }
}
