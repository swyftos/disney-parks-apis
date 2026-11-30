package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.chat_markers.element.ChatMarkersElements;

/* JADX INFO: loaded from: classes5.dex */
public class ChatMarkersElements$AcknowledgedExtension extends ChatMarkersElements$ChatMarkerExtensionWithId {
    public static final String ELEMENT = ChatMarkersState.acknowledged.toString();

    public ChatMarkersElements$AcknowledgedExtension(String id) {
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

    public static ChatMarkersElements$AcknowledgedExtension from(Message message) {
        return (ChatMarkersElements$AcknowledgedExtension) message.getExtension(ELEMENT, ChatMarkersElements.NAMESPACE);
    }
}
