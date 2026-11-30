package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers;

import org.jivesoftware.smack.chat2.Chat;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: classes5.dex */
public interface ChatMarkersListener {
    void newChatMarkerMessage(ChatMarkersState chatMarkersState, Message message, Chat chat);
}
