package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualEntryChatRepositoryImpl_Factory implements Factory<VirtualEntryChatRepositoryImpl> {
    private final Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider;

    private VirtualEntryChatRepositoryImpl_Factory(Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider) {
        this.localDataSourceProvider = localDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public VirtualEntryChatRepositoryImpl get() {
        return newInstance(this.localDataSourceProvider.get());
    }

    public static VirtualEntryChatRepositoryImpl_Factory create(Provider<VirtualGuestServicesLocalDataSource> localDataSourceProvider) {
        return new VirtualEntryChatRepositoryImpl_Factory(localDataSourceProvider);
    }

    public static VirtualEntryChatRepositoryImpl newInstance(VirtualGuestServicesLocalDataSource localDataSource) {
        return new VirtualEntryChatRepositoryImpl(localDataSource);
    }
}
