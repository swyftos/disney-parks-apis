package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;
import org.jivesoftware.smackx.chat_markers.element.ChatMarkersElements;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatMarkersElements$MarkableExtension implements ExtensionElement {
    public static final ChatMarkersElements$MarkableExtension INSTANCE = new ChatMarkersElements$MarkableExtension();
    public static final String ELEMENT = ChatMarkersState.markable.toString();

    private ChatMarkersElements$MarkableExtension() {
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return ChatMarkersElements.NAMESPACE;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.closeEmptyElement();
        return xmlStringBuilder;
    }

    public static ChatMarkersElements$MarkableExtension from(Message message) {
        if (((ChatMarkersElements.MarkableExtension) message.getExtension(ELEMENT, ChatMarkersElements.NAMESPACE)) != null) {
            return INSTANCE;
        }
        return null;
    }
}
