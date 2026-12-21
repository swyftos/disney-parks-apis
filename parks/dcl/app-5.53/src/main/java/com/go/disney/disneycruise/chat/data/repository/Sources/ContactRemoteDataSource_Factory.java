package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ContactRemoteDataSource_Factory implements Factory<ContactRemoteDataSource> {
    private final Provider<ChatClient> chatClientProvider;
    private final Provider<GuestApiClient> guestApiClientProvider;
    private final Provider<UserDataValues> userDataValuesProvider;

    private ContactRemoteDataSource_Factory(Provider<ChatClient> chatClientProvider, Provider<GuestApiClient> guestApiClientProvider, Provider<UserDataValues> userDataValuesProvider) {
        this.chatClientProvider = chatClientProvider;
        this.guestApiClientProvider = guestApiClientProvider;
        this.userDataValuesProvider = userDataValuesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ContactRemoteDataSource m666get() {
        return newInstance((ChatClient) this.chatClientProvider.get(), (GuestApiClient) this.guestApiClientProvider.get(), (UserDataValues) this.userDataValuesProvider.get());
    }

    public static ContactRemoteDataSource_Factory create(Provider<ChatClient> chatClientProvider, Provider<GuestApiClient> guestApiClientProvider, Provider<UserDataValues> userDataValuesProvider) {
        return new ContactRemoteDataSource_Factory(chatClientProvider, guestApiClientProvider, userDataValuesProvider);
    }

    public static ContactRemoteDataSource newInstance(ChatClient chatClient, GuestApiClient guestApiClient, UserDataValues userDataValues) {
        return new ContactRemoteDataSource(chatClient, guestApiClient, userDataValues);
    }
}
