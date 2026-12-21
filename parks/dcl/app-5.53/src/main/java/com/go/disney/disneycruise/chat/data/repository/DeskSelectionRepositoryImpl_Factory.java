package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeskSelectionRepositoryImpl_Factory implements Factory<DeskSelectionRepositoryImpl> {
    private final Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider;
    private final Provider<VirtualGuestServicesManager> virtualGuestServicesManagerProvider;

    private DeskSelectionRepositoryImpl_Factory(Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider, Provider<VirtualGuestServicesManager> virtualGuestServicesManagerProvider) {
        this.localDataSourceProvider = localDataSourceProvider;
        this.virtualGuestServicesManagerProvider = virtualGuestServicesManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeskSelectionRepositoryImpl m630get() {
        return newInstance((VirtualGuestServicesLocalDataSource) this.localDataSourceProvider.get(), (VirtualGuestServicesManager) this.virtualGuestServicesManagerProvider.get());
    }

    public static DeskSelectionRepositoryImpl_Factory create(Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider, Provider<VirtualGuestServicesManager> virtualGuestServicesManagerProvider) {
        return new DeskSelectionRepositoryImpl_Factory(localDataSourceProvider, virtualGuestServicesManagerProvider);
    }

    public static DeskSelectionRepositoryImpl newInstance(VirtualGuestServicesLocalDataSource localDataSource, VirtualGuestServicesManager virtualGuestServicesManager) {
        return new DeskSelectionRepositoryImpl(localDataSource, virtualGuestServicesManager);
    }
}
