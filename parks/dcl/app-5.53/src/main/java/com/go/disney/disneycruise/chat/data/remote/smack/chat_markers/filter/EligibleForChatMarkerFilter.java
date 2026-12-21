package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.filter;

import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smackx.chatstates.ChatState;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class EligibleForChatMarkerFilter extends StanzaExtensionFilter {
    public static final EligibleForChatMarkerFilter INSTANCE = new EligibleForChatMarkerFilter("http://jabber.org/protocol/chatstates");

    private EligibleForChatMarkerFilter(String namespace) {
        super(namespace);
    }

    public boolean accept(Stanza message) {
        if (!message.hasStanzaIdSet()) {
            return false;
        }
        if (!super.accept(message)) {
            return true;
        }
        try {
            return ChatState.valueOf(message.getExtension("http://jabber.org/protocol/chatstates").getElementName()) == ChatState.active;
        } catch (Exception unused) {
        }
    }
}
