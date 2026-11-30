package com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener;

import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: classes5.dex */
public interface GroupMessageAckFromServer {
    void groupMessageSentFailed(final String stanzaId);

    void groupMessageSentSuccessfully(final Message message);
}
