package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.chat_markers.element.ChatMarkersElements;

/* JADX INFO: loaded from: classes5.dex */
public class ChatMarkersElements$DisplayedExtension extends ChatMarkersElements$ChatMarkerExtensionWithId {
    public static final String ELEMENT = ChatMarkersState.displayed.toString();

    public ChatMarkersElements$DisplayedExtension(String id) {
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

    public static ChatMarkersElements$DisplayedExtension from(Message message) {
        ChatMarkersElements.DisplayedExtension displayedExtension = (ChatMarkersElements.DisplayedExtension) message.getExtension(ELEMENT, ChatMarkersElements.NAMESPACE);
        if (displayedExtension != null) {
            return new ChatMarkersElements$DisplayedExtension(displayedExtension.getId());
        }
        return null;
    }
}
