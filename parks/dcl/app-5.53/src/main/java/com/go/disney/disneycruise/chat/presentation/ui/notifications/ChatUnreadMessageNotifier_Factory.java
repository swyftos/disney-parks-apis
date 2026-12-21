package com.go.disney.disneycruise.chat.presentation.ui.notifications;

import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatUnreadMessageNotifier_Factory implements Factory<ChatUnreadMessageNotifier> {
    private final Provider<Application> applicationProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<Intent> onBoardentryPointIntentProvider;
    private final Provider<Resources> resProvider;

    private ChatUnreadMessageNotifier_Factory(Provider<Application> applicationProvider, Provider<Resources> resProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<GuestData> guestDataProvider, Provider<Intent> onBoardentryPointIntentProvider) {
        this.applicationProvider = applicationProvider;
        this.resProvider = resProvider;
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.guestDataProvider = guestDataProvider;
        this.onBoardentryPointIntentProvider = onBoardentryPointIntentProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatUnreadMessageNotifier m818get() {
        return newInstance((Application) this.applicationProvider.get(), (Resources) this.resProvider.get(), (ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (GuestData) this.guestDataProvider.get(), (Intent) this.onBoardentryPointIntentProvider.get());
    }

    public static ChatUnreadMessageNotifier_Factory create(Provider<Application> applicationProvider, Provider<Resources> resProvider, Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<GuestData> guestDataProvider, Provider<Intent> onBoardentryPointIntentProvider) {
        return new ChatUnreadMessageNotifier_Factory(applicationProvider, resProvider, chatMessageRepositoryProvider, guestDataProvider, onBoardentryPointIntentProvider);
    }

    public static ChatUnreadMessageNotifier newInstance(Application application, Resources res, ChatMessageRepository chatMessageRepository, GuestData guestData, Intent onBoardentryPointIntent) {
        return new ChatUnreadMessageNotifier(application, res, chatMessageRepository, guestData, onBoardentryPointIntent);
    }
}
