package com.go.disney.disneycruise.onboard.repositories;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardPNRepository_Factory implements Factory<OnBoardPNRepository> {
    private final Provider<ChatClient> chatClientProvider;
    private final Provider<CoroutineDispatcher> defaultDispatcherProvider;
    private final Provider<GuestData> guestDataProvider;

    private OnBoardPNRepository_Factory(Provider<ChatClient> chatClientProvider, Provider<GuestData> guestDataProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider) {
        this.chatClientProvider = chatClientProvider;
        this.guestDataProvider = guestDataProvider;
        this.defaultDispatcherProvider = defaultDispatcherProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardPNRepository m1628get() {
        return newInstance((ChatClient) this.chatClientProvider.get(), (GuestData) this.guestDataProvider.get(), (CoroutineDispatcher) this.defaultDispatcherProvider.get());
    }

    public static OnBoardPNRepository_Factory create(Provider<ChatClient> chatClientProvider, Provider<GuestData> guestDataProvider, Provider<CoroutineDispatcher> defaultDispatcherProvider) {
        return new OnBoardPNRepository_Factory(chatClientProvider, guestDataProvider, defaultDispatcherProvider);
    }

    public static OnBoardPNRepository newInstance(ChatClient chatClient, GuestData guestData, CoroutineDispatcher defaultDispatcher) {
        return new OnBoardPNRepository(chatClient, guestData, defaultDispatcher);
    }
}
