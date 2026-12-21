package com.go.disney.disneycruise.chat.data.managers;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetGuestsManager m578get() {
        return newInstance((ContactLocalDataSource) this.contactLocalDataSourceProvider.get(), (ContactRemoteDataSource) this.contactRemoteDataSourceProvider.get(), (GuestData) this.guestDataProvider.get(), (CoroutineDispatcher) this.dispatcherProvider.get());
    }

    public static GetGuestsManager_Factory create(Provider<ContactLocalDataSource> contactLocalDataSourceProvider, Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider, Provider<GuestData> guestDataProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new GetGuestsManager_Factory(contactLocalDataSourceProvider, contactRemoteDataSourceProvider, guestDataProvider, dispatcherProvider);
    }

    public static GetGuestsManager newInstance(ContactLocalDataSource contactLocalDataSource, ContactRemoteDataSource contactRemoteDataSource, GuestData guestData, CoroutineDispatcher dispatcher) {
        return new GetGuestsManager(contactLocalDataSource, contactRemoteDataSource, guestData, dispatcher);
    }
}
