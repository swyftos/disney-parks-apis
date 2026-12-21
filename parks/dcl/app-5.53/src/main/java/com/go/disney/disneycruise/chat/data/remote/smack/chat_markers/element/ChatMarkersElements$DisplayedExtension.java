package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.chat_markers.element.ChatMarkersElements;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatMarkersElements$DisplayedExtension extends ChatMarkersElements$ChatMarkerExtensionWithId {
    public static final String ELEMENT = ChatMarkersState.displayed.toString();

    public ChatMarkersElements$DisplayedExtension(String id) {
        super(id);
    }

    public String getElementName() {
        return ELEMENT;
    }

    public String getNamespace() {
        return "urn:xmpp:chat-markers:0";
    }

    public static ChatMarkersElements$DisplayedExtension from(Message message) {
        ChatMarkersElements.DisplayedExtension extension = message.getExtension(ELEMENT, "urn:xmpp:chat-markers:0");
        if (extension != null) {
            return new ChatMarkersElements$DisplayedExtension(extension.getId());
        }
        return null;
    }
}
