package com.go.disney.disneycruise.onboard.data.muster;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MusterDrillManager_Factory implements Factory<MusterDrillManager> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<MusterDrillSettings> musterDrillSettingsProvider;

    private MusterDrillManager_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<GuestData> guestDataProvider, Provider<MusterDrillSettings> musterDrillSettingsProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.guestDataProvider = guestDataProvider;
        this.musterDrillSettingsProvider = musterDrillSettingsProvider;
    }

    @Override // javax.inject.Provider
    public MusterDrillManager get() {
        return newInstance(this.assemblyServiceApiClientProvider.get(), this.guestDataProvider.get(), this.musterDrillSettingsProvider.get());
    }

    public static MusterDrillManager_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<GuestData> guestDataProvider, Provider<MusterDrillSettings> musterDrillSettingsProvider) {
        return new MusterDrillManager_Factory(assemblyServiceApiClientProvider, guestDataProvider, musterDrillSettingsProvider);
    }

    public static MusterDrillManager newInstance(AssemblyServiceApiClient assemblyServiceApiClient, GuestData guestData, MusterDrillSettings musterDrillSettings) {
        return new MusterDrillManager(assemblyServiceApiClient, guestData, musterDrillSettings);
    }
}
