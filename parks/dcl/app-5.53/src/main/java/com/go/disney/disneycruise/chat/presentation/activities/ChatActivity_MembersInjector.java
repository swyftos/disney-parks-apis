package com.go.disney.disneycruise.chat.presentation.activities;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.PushNotificationsAnalytics;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatActivity_MembersInjector implements MembersInjector<ChatActivity> {
    public static void injectChatViewModelFactory(ChatActivity instance, ChatViewModelFactory chatViewModelFactory) {
        instance.chatViewModelFactory = chatViewModelFactory;
    }

    public static void injectChatAnalytics(ChatActivity instance, ChatAnalytics chatAnalytics) {
        instance.chatAnalytics = chatAnalytics;
    }

    public static void injectPushNotificationsAnalytics(ChatActivity instance, PushNotificationsAnalytics pushNotificationsAnalytics) {
        instance.pushNotificationsAnalytics = pushNotificationsAnalytics;
    }

    public static void injectGuestData(ChatActivity instance, GuestData guestData) {
        instance.guestData = guestData;
    }
}
