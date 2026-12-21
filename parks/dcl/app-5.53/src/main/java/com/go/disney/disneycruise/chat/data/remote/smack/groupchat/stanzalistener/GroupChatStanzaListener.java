package com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener;

import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class GroupChatStanzaListener implements StanzaListener {
    protected final Message message;

    GroupChatStanzaListener(final Message message) {
        this.message = message;
    }
}
