package com.go.disney.disneycruise.onboard.embarking;

import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeToOnboardEmbarking_Factory implements Factory<AtHomeToOnboardEmbarking> {
    private final Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider;
    private final Provider<AtHomeToOnboardSettings> atHomeToOnboardSettingsProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private AtHomeToOnboardEmbarking_Factory(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<AtHomeToOnboardSettings> atHomeToOnboardSettingsProvider) {
        this.atHomeToOnboardDataSourceProvider = atHomeToOnboardDataSourceProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.atHomeToOnboardSettingsProvider = atHomeToOnboardSettingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeToOnboardEmbarking m1416get() {
        return newInstance((AtHomeToOnboardDataSource) this.atHomeToOnboardDataSourceProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), (AtHomeToOnboardSettings) this.atHomeToOnboardSettingsProvider.get());
    }

    public static AtHomeToOnboardEmbarking_Factory create(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<AtHomeToOnboardSettings> atHomeToOnboardSettingsProvider) {
        return new AtHomeToOnboardEmbarking_Factory(atHomeToOnboardDataSourceProvider, voyageShipDataProvider, atHomeToOnboardSettingsProvider);
    }

    public static AtHomeToOnboardEmbarking newInstance(AtHomeToOnboardDataSource atHomeToOnboardDataSource, VoyageShipData voyageShipData, AtHomeToOnboardSettings atHomeToOnboardSettings) {
        return new AtHomeToOnboardEmbarking(atHomeToOnboardDataSource, voyageShipData, atHomeToOnboardSettings);
    }
}
