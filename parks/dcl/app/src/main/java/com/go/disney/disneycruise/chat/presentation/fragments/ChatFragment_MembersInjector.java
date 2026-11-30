package com.go.disney.disneycruise.chat.presentation.fragments;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatFragment_MembersInjector implements MembersInjector<ChatFragment> {
    public static void injectChatViewModelFactory(ChatFragment instance, ChatViewModelFactory chatViewModelFactory) {
        instance.chatViewModelFactory = chatViewModelFactory;
    }

    public static void injectChatAnalytics(ChatFragment instance, ChatAnalytics chatAnalytics) {
        instance.chatAnalytics = chatAnalytics;
    }
}
