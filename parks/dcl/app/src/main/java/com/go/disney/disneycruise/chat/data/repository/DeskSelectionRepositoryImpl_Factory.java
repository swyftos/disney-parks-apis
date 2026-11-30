package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DeskSelectionRepositoryImpl_Factory implements Factory<DeskSelectionRepositoryImpl> {
    private final Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider;
    private final Provider<VirtualGuestServicesManager> virtualGuestServicesManagerProvider;

    private DeskSelectionRepositoryImpl_Factory(Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider, Provider<VirtualGuestServicesManager> virtualGuestServicesManagerProvider) {
        this.localDataSourceProvider = localDataSourceProvider;
        this.virtualGuestServicesManagerProvider = virtualGuestServicesManagerProvider;
    }

    @Override // javax.inject.Provider
    public DeskSelectionRepositoryImpl get() {
        return newInstance(this.localDataSourceProvider.get(), this.virtualGuestServicesManagerProvider.get());
    }

    public static DeskSelectionRepositoryImpl_Factory create(Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider, Provider<VirtualGuestServicesManager> virtualGuestServicesManagerProvider) {
        return new DeskSelectionRepositoryImpl_Factory(localDataSourceProvider, virtualGuestServicesManagerProvider);
    }

    public static DeskSelectionRepositoryImpl newInstance(VirtualGuestServicesLocalDataSource localDataSource, VirtualGuestServicesManager virtualGuestServicesManager) {
        return new DeskSelectionRepositoryImpl(localDataSource, virtualGuestServicesManager);
    }
}
