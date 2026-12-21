package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatMarkersElements$AcknowledgedExtension extends ChatMarkersElements$ChatMarkerExtensionWithId {
    public static final String ELEMENT = ChatMarkersState.acknowledged.toString();

    public ChatMarkersElements$AcknowledgedExtension(String id) {
        super(id);
    }

    public String getElementName() {
        return ELEMENT;
    }

    public String getNamespace() {
        return "urn:xmpp:chat-markers:0";
    }

    public static ChatMarkersElements$AcknowledgedExtension from(Message message) {
        return (ChatMarkersElements$AcknowledgedExtension) message.getExtension(ELEMENT, "urn:xmpp:chat-markers:0");
    }
}
