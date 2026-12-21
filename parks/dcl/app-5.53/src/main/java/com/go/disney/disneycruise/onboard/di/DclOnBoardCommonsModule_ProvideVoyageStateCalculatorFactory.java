package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory implements Factory<VoyageStateCalculator> {
    private final DclOnBoardCommonsModule module;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        this.module = module;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VoyageStateCalculator m1407get() {
        return provideVoyageStateCalculator(this.module, (VoyageShipData) this.voyageShipDataProvider.get(), (NetworkConnectionHelper) this.networkConnectionHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory create(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory(module, voyageShipDataProvider, networkConnectionHelperProvider);
    }

    public static VoyageStateCalculator provideVoyageStateCalculator(DclOnBoardCommonsModule instance, VoyageShipData voyageShipData, NetworkConnectionHelper networkConnectionHelper) {
        return (VoyageStateCalculator) Preconditions.checkNotNullFromProvides(instance.provideVoyageStateCalculator(voyageShipData, networkConnectionHelper));
    }
}
