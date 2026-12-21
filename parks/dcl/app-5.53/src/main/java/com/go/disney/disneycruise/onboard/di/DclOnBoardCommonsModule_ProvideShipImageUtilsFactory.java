package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideShipImageUtilsFactory implements Factory<ShipImageUtils> {
    private final DclOnBoardCommonsModule module;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclOnBoardCommonsModule_ProvideShipImageUtilsFactory(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider) {
        this.module = module;
        this.voyageShipDataProvider = voyageShipDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShipImageUtils m1403get() {
        return provideShipImageUtils(this.module, (VoyageShipData) this.voyageShipDataProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideShipImageUtilsFactory create(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider) {
        return new DclOnBoardCommonsModule_ProvideShipImageUtilsFactory(module, voyageShipDataProvider);
    }

    public static ShipImageUtils provideShipImageUtils(DclOnBoardCommonsModule instance, VoyageShipData voyageShipData) {
        return (ShipImageUtils) Preconditions.checkNotNullFromProvides(instance.provideShipImageUtils(voyageShipData));
    }
}
