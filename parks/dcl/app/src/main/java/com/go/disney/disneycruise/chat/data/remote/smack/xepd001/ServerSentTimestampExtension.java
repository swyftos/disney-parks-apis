package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: classes5.dex */
public class ServerSentTimestampExtension implements ExtensionElement {
    private String timestamp;

    ServerSentTimestampExtension(String timestamp) {
        this.timestamp = timestamp;
    }

    public static void copyServerSentTimestamp(final Message origin, final Message destiny) {
        ServerSentTimestampExtension serverSentTimestampExtension = (ServerSentTimestampExtension) origin.getExtension("serverSent", "com.disney.cruise");
        if (serverSentTimestampExtension != null) {
            destiny.addExtension(serverSentTimestampExtension);
        }
    }

    public static String getServerSentTimestamp(final Message message) {
        ServerSentTimestampExtension serverSentTimestampExtension = (ServerSentTimestampExtension) message.getExtension("serverSent", "com.disney.cruise");
        return serverSentTimestampExtension == null ? "" : serverSentTimestampExtension.timestamp;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "com.disney.cruise";
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return "serverSent";
    }

    @Override // org.jivesoftware.smack.packet.Element
    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append((CharSequence) this.timestamp);
        xmlStringBuilder.closeElement("serverSent");
        return xmlStringBuilder;
    }
}
