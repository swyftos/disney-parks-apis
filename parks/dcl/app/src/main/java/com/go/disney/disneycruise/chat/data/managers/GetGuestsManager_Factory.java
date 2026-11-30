package com.go.disney.disneycruise.chat.data.managers;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class GetGuestsManager_Factory implements Factory<GetGuestsManager> {
    private final Provider<ContactLocalDataSource> contactLocalDataSourceProvider;
    private final Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<GuestData> guestDataProvider;

    private GetGuestsManager_Factory(Provider<ContactLocalDataSource> contactLocalDataSourceProvider, Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider, Provider<GuestData> guestDataProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.contactLocalDataSourceProvider = contactLocalDataSourceProvider;
        this.contactRemoteDataSourceProvider = contactRemoteDataSourceProvider;
        this.guestDataProvider = guestDataProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public GetGuestsManager get() {
        return newInstance(this.contactLocalDataSourceProvider.get(), this.contactRemoteDataSourceProvider.get(), this.guestDataProvider.get(), this.dispatcherProvider.get());
    }

    public static GetGuestsManager_Factory create(Provider<ContactLocalDataSource> contactLocalDataSourceProvider, Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider, Provider<GuestData> guestDataProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new GetGuestsManager_Factory(contactLocalDataSourceProvider, contactRemoteDataSourceProvider, guestDataProvider, dispatcherProvider);
    }

    public static GetGuestsManager newInstance(ContactLocalDataSource contactLocalDataSource, ContactRemoteDataSource contactRemoteDataSource, GuestData guestData, CoroutineDispatcher dispatcher) {
        return new GetGuestsManager(contactLocalDataSource, contactRemoteDataSource, guestData, dispatcher);
    }
}
