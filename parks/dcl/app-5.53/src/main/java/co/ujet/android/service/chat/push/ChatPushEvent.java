package co.ujet.android.service.chat.push;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001\u0082\u0001\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Lco/ujet/android/service/chat/push/ChatPushEvent;", "", "Lco/ujet/android/service/chat/push/ChatAssigned;", "Lco/ujet/android/service/chat/push/ChatChannelCreated;", "Lco/ujet/android/service/chat/push/ChatDismissed;", "Lco/ujet/android/service/chat/push/ChatEnded;", "Lco/ujet/android/service/chat/push/ChatMessageReceived;", "Lco/ujet/android/service/chat/push/ChatTransferred;", "Lco/ujet/android/service/chat/push/CustomNotification;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public abstract class ChatPushEvent {
    public final int a;

    public ChatPushEvent(int i) {
        this.a = i;
    }
}
