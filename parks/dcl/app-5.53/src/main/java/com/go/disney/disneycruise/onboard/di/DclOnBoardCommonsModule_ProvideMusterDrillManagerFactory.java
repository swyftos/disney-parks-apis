package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.settings.MusterDrillSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideMusterDrillManagerFactory implements Factory<MusterDrillManager> {
    private final Provider<AssemblyServiceApiClient> clientProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<MusterDrillSettings> musterDrillSettingsProvider;

    private DclOnBoardCommonsModule_ProvideMusterDrillManagerFactory(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<AssemblyServiceApiClient> clientProvider, Provider<MusterDrillSettings> musterDrillSettingsProvider) {
        this.module = module;
        this.guestDataProvider = guestDataProvider;
        this.clientProvider = clientProvider;
        this.musterDrillSettingsProvider = musterDrillSettingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MusterDrillManager m1392get() {
        return provideMusterDrillManager(this.module, (GuestData) this.guestDataProvider.get(), (AssemblyServiceApiClient) this.clientProvider.get(), (MusterDrillSettings) this.musterDrillSettingsProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideMusterDrillManagerFactory create(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<AssemblyServiceApiClient> clientProvider, Provider<MusterDrillSettings> musterDrillSettingsProvider) {
        return new DclOnBoardCommonsModule_ProvideMusterDrillManagerFactory(module, guestDataProvider, clientProvider, musterDrillSettingsProvider);
    }

    public static MusterDrillManager provideMusterDrillManager(DclOnBoardCommonsModule instance, GuestData guestData, AssemblyServiceApiClient client, MusterDrillSettings musterDrillSettings) {
        return (MusterDrillManager) Preconditions.checkNotNullFromProvides(instance.provideMusterDrillManager(guestData, client, musterDrillSettings));
    }
}
