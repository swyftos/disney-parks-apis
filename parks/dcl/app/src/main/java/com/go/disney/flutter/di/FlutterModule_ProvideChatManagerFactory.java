package com.go.disney.flutter.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.flutter.managers.ChatManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterModule_ProvideChatManagerFactory implements Factory<ChatManager> {
    public static ChatManager provideChatManager(FlutterModule instance, ChatMessageRepository chatMessageRepository, GuestData guestData, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        return (ChatManager) Preconditions.checkNotNullFromProvides(instance.provideChatManager(chatMessageRepository, guestData, refreshSchedulerLiveData));
    }
}
