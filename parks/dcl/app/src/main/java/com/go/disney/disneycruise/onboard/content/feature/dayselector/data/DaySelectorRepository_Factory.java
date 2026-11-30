package com.go.disney.disneycruise.onboard.content.feature.dayselector.data;

import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDatabaseSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DaySelectorRepository_Factory implements Factory<DaySelectorRepository> {
    private final Provider<DaySelectorDatabaseSource> daySelectorDatabaseSourceProvider;
    private final Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider;

    private DaySelectorRepository_Factory(Provider<DaySelectorDatabaseSource> daySelectorDatabaseSourceProvider, Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider) {
        this.daySelectorDatabaseSourceProvider = daySelectorDatabaseSourceProvider;
        this.selectedVoyageDayDataSourceProvider = selectedVoyageDayDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public DaySelectorRepository get() {
        return newInstance(this.daySelectorDatabaseSourceProvider.get(), this.selectedVoyageDayDataSourceProvider.get());
    }

    public static DaySelectorRepository_Factory create(Provider<DaySelectorDatabaseSource> daySelectorDatabaseSourceProvider, Provider<SelectedVoyageDayDataSource> selectedVoyageDayDataSourceProvider) {
        return new DaySelectorRepository_Factory(daySelectorDatabaseSourceProvider, selectedVoyageDayDataSourceProvider);
    }

    public static DaySelectorRepository newInstance(DaySelectorDatabaseSource daySelectorDatabaseSource, SelectedVoyageDayDataSource selectedVoyageDayDataSource) {
        return new DaySelectorRepository(daySelectorDatabaseSource, selectedVoyageDayDataSource);
    }
}
