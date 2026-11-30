package com.go.disney.disneycruise.chat.data.repository.Sources;

import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ContactRemoteDataSource_Factory implements Factory<ContactRemoteDataSource> {
    private final Provider<ChatClient> chatClientProvider;
    private final Provider<GuestApiClient> guestApiClientProvider;
    private final Provider<UserDataValues> userDataValuesProvider;

    private ContactRemoteDataSource_Factory(Provider<ChatClient> chatClientProvider, Provider<GuestApiClient> guestApiClientProvider, Provider<UserDataValues> userDataValuesProvider) {
        this.chatClientProvider = chatClientProvider;
        this.guestApiClientProvider = guestApiClientProvider;
        this.userDataValuesProvider = userDataValuesProvider;
    }

    @Override // javax.inject.Provider
    public ContactRemoteDataSource get() {
        return newInstance(this.chatClientProvider.get(), this.guestApiClientProvider.get(), this.userDataValuesProvider.get());
    }

    public static ContactRemoteDataSource_Factory create(Provider<ChatClient> chatClientProvider, Provider<GuestApiClient> guestApiClientProvider, Provider<UserDataValues> userDataValuesProvider) {
        return new ContactRemoteDataSource_Factory(chatClientProvider, guestApiClientProvider, userDataValuesProvider);
    }

    public static ContactRemoteDataSource newInstance(ChatClient chatClient, GuestApiClient guestApiClient, UserDataValues userDataValues) {
        return new ContactRemoteDataSource(chatClient, guestApiClient, userDataValues);
    }
}
