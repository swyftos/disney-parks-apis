package com.go.disney.disneycruise.chat.presentation.activities;

import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxNavigationViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatInboxActivity_MembersInjector implements MembersInjector<ChatInboxActivity> {
    public static void injectChatInboxNavigationViewModelFactory(ChatInboxActivity instance, ChatInboxNavigationViewModelFactory chatInboxNavigationViewModelFactory) {
        instance.chatInboxNavigationViewModelFactory = chatInboxNavigationViewModelFactory;
    }
}
