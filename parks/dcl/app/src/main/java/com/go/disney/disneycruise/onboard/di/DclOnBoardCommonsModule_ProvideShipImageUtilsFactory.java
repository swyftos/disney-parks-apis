package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideShipImageUtilsFactory implements Factory<ShipImageUtils> {
    private final DclOnBoardCommonsModule module;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclOnBoardCommonsModule_ProvideShipImageUtilsFactory(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider) {
        this.module = module;
        this.voyageShipDataProvider = voyageShipDataProvider;
    }

    @Override // javax.inject.Provider
    public ShipImageUtils get() {
        return provideShipImageUtils(this.module, this.voyageShipDataProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideShipImageUtilsFactory create(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider) {
        return new DclOnBoardCommonsModule_ProvideShipImageUtilsFactory(module, voyageShipDataProvider);
    }

    public static ShipImageUtils provideShipImageUtils(DclOnBoardCommonsModule instance, VoyageShipData voyageShipData) {
        return (ShipImageUtils) Preconditions.checkNotNullFromProvides(instance.provideShipImageUtils(voyageShipData));
    }
}
