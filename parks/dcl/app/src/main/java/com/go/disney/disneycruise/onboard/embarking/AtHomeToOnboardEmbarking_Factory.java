package com.go.disney.disneycruise.onboard.embarking;

import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeToOnboardEmbarking_Factory implements Factory<AtHomeToOnboardEmbarking> {
    private final Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider;
    private final Provider<AtHomeToOnboardSettings> atHomeToOnboardSettingsProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private AtHomeToOnboardEmbarking_Factory(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<AtHomeToOnboardSettings> atHomeToOnboardSettingsProvider) {
        this.atHomeToOnboardDataSourceProvider = atHomeToOnboardDataSourceProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.atHomeToOnboardSettingsProvider = atHomeToOnboardSettingsProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeToOnboardEmbarking get() {
        return newInstance(this.atHomeToOnboardDataSourceProvider.get(), this.voyageShipDataProvider.get(), this.atHomeToOnboardSettingsProvider.get());
    }

    public static AtHomeToOnboardEmbarking_Factory create(Provider<AtHomeToOnboardDataSource> atHomeToOnboardDataSourceProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<AtHomeToOnboardSettings> atHomeToOnboardSettingsProvider) {
        return new AtHomeToOnboardEmbarking_Factory(atHomeToOnboardDataSourceProvider, voyageShipDataProvider, atHomeToOnboardSettingsProvider);
    }

    public static AtHomeToOnboardEmbarking newInstance(AtHomeToOnboardDataSource atHomeToOnboardDataSource, VoyageShipData voyageShipData, AtHomeToOnboardSettings atHomeToOnboardSettings) {
        return new AtHomeToOnboardEmbarking(atHomeToOnboardDataSource, voyageShipData, atHomeToOnboardSettings);
    }
}
