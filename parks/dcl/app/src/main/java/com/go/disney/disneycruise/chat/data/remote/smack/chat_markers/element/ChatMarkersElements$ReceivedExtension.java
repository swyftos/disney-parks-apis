package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.chat_markers.element.ChatMarkersElements;

/* JADX INFO: loaded from: classes5.dex */
public class ChatMarkersElements$ReceivedExtension extends ChatMarkersElements$ChatMarkerExtensionWithId {
    public static final String ELEMENT = ChatMarkersState.received.toString();

    public ChatMarkersElements$ReceivedExtension(String id) {
        super(id);
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return ChatMarkersElements.NAMESPACE;
    }

    public static ChatMarkersElements$ReceivedExtension from(Message message) {
        ChatMarkersElements.ReceivedExtension receivedExtension = (ChatMarkersElements.ReceivedExtension) message.getExtension(ELEMENT, ChatMarkersElements.NAMESPACE);
        if (receivedExtension != null) {
            return new ChatMarkersElements$ReceivedExtension(receivedExtension.getId());
        }
        return null;
    }
}
