package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.element;

import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ChatMarkersElements$ChatMarkerExtensionWithId implements ExtensionElement {
    protected final String id;

    protected ChatMarkersElements$ChatMarkerExtensionWithId(String id) {
        this.id = (String) StringUtils.requireNotNullOrEmpty(id, "Message ID must not be null");
    }

    public final String getId() {
        return this.id;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public final CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.attribute("id", this.id);
        xmlStringBuilder.closeEmptyElement();
        return xmlStringBuilder;
    }
}
