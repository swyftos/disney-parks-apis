package com.go.disney.disneycruise.onboard.content.feature.dayselector.data;

import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDatabaseSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaySelectorRepository_Factory implements Factory<DaySelectorRepository> {
    private final Provider<DaySelectorDatabaseSource> daySelectorDatabaseSourceProvider;
    private final Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider;

    private DaySelectorRepository_Factory(Provider<DaySelectorDatabaseSource> daySelectorDatabaseSourceProvider, Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider) {
        this.daySelectorDatabaseSourceProvider = daySelectorDatabaseSourceProvider;
        this.selectedVoyageDayDataSourceProvider = selectedVoyageDayDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DaySelectorRepository m1245get() {
        return newInstance((DaySelectorDatabaseSource) this.daySelectorDatabaseSourceProvider.get(), (SelectedVoyageDayDataSource) this.selectedVoyageDayDataSourceProvider.get());
    }

    public static DaySelectorRepository_Factory create(Provider<DaySelectorDatabaseSource> daySelectorDatabaseSourceProvider, Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider) {
        return new DaySelectorRepository_Factory(daySelectorDatabaseSourceProvider, selectedVoyageDayDataSourceProvider);
    }

    public static DaySelectorRepository newInstance(DaySelectorDatabaseSource daySelectorDatabaseSource, SelectedVoyageDayDataSource selectedVoyageDayDataSource) {
        return new DaySelectorRepository(daySelectorDatabaseSource, selectedVoyageDayDataSource);
    }
}
