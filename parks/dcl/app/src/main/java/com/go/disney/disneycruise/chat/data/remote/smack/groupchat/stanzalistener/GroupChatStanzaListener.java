package com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener;

import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GroupChatStanzaListener implements StanzaListener {
    protected final Message message;

    GroupChatStanzaListener(final Message message) {
        this.message = message;
    }
}
