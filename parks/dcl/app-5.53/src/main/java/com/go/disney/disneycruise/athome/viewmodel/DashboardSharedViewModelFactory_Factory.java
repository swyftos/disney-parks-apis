package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DashboardSharedViewModelFactory_Factory implements Factory<DashboardSharedViewModelFactory> {
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;

    private DashboardSharedViewModelFactory_Factory(Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DashboardSharedViewModelFactory m526get() {
        return newInstance((AtHomeGuestData) this.atHomeGuestDataProvider.get());
    }

    public static DashboardSharedViewModelFactory_Factory create(Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        return new DashboardSharedViewModelFactory_Factory(atHomeGuestDataProvider);
    }

    public static DashboardSharedViewModelFactory newInstance(AtHomeGuestData atHomeGuestData) {
        return new DashboardSharedViewModelFactory(atHomeGuestData);
    }
}
