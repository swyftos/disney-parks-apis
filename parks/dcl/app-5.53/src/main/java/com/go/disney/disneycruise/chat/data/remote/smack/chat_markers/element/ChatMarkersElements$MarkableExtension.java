package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatMarkersElements$MarkableExtension implements ExtensionElement {
    public static final ChatMarkersElements$MarkableExtension INSTANCE = new ChatMarkersElements$MarkableExtension();
    public static final String ELEMENT = ChatMarkersState.markable.toString();

    private ChatMarkersElements$MarkableExtension() {
    }

    public String getElementName() {
        return ELEMENT;
    }

    public String getNamespace() {
        return "urn:xmpp:chat-markers:0";
    }

    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.closeEmptyElement();
        return xmlStringBuilder;
    }

    public static ChatMarkersElements$MarkableExtension from(Message message) {
        if (message.getExtension(ELEMENT, "urn:xmpp:chat-markers:0") != null) {
            return INSTANCE;
        }
        return null;
    }
}
