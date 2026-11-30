package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory implements Factory<VoyageStateCalculator> {
    private final DclOnBoardCommonsModule module;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        this.module = module;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
    }

    @Override // javax.inject.Provider
    public VoyageStateCalculator get() {
        return provideVoyageStateCalculator(this.module, this.voyageShipDataProvider.get(), this.networkConnectionHelperProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory create(DclOnBoardCommonsModule module, Provider<VoyageShipData> voyageShipDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider) {
        return new DclOnBoardCommonsModule_ProvideVoyageStateCalculatorFactory(module, voyageShipDataProvider, networkConnectionHelperProvider);
    }

    public static VoyageStateCalculator provideVoyageStateCalculator(DclOnBoardCommonsModule instance, VoyageShipData voyageShipData, NetworkConnectionHelper networkConnectionHelper) {
        return (VoyageStateCalculator) Preconditions.checkNotNullFromProvides(instance.provideVoyageStateCalculator(voyageShipData, networkConnectionHelper));
    }
}
