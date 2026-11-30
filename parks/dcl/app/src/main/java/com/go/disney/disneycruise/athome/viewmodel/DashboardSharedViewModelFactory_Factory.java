package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DashboardSharedViewModelFactory_Factory implements Factory<DashboardSharedViewModelFactory> {
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;

    private DashboardSharedViewModelFactory_Factory(Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
    }

    @Override // javax.inject.Provider
    public DashboardSharedViewModelFactory get() {
        return newInstance(this.atHomeGuestDataProvider.get());
    }

    public static DashboardSharedViewModelFactory_Factory create(Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        return new DashboardSharedViewModelFactory_Factory(atHomeGuestDataProvider);
    }

    public static DashboardSharedViewModelFactory newInstance(AtHomeGuestData atHomeGuestData) {
        return new DashboardSharedViewModelFactory(atHomeGuestData);
    }
}
