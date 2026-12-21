package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.filter;

import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatMarkersFilter extends StanzaExtensionFilter {
    public static final StanzaFilter INSTANCE = new ChatMarkersFilter("urn:xmpp:chat-markers:0");

    private ChatMarkersFilter(String namespace) {
        super(namespace);
    }
}
