package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: classes5.dex */
public class ServerReceivedTimestampExtension implements ExtensionElement {
    private String timestamp;

    ServerReceivedTimestampExtension(String timestamp) {
        this.timestamp = timestamp;
    }

    public static void copyServerReceivedTimestamp(final Message origin, final Message destiny) {
        ServerReceivedTimestampExtension serverReceivedTimestampExtension = (ServerReceivedTimestampExtension) origin.getExtension("serverReceived", "com.disney.cruise");
        if (serverReceivedTimestampExtension != null) {
            destiny.addExtension(serverReceivedTimestampExtension);
        }
    }

    public static String getServerReceivedTimestamp(final Message message) {
        ServerReceivedTimestampExtension serverReceivedTimestampExtension = (ServerReceivedTimestampExtension) message.getExtension("serverReceived", "com.disney.cruise");
        return serverReceivedTimestampExtension == null ? "" : serverReceivedTimestampExtension.timestamp;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "com.disney.cruise";
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return "serverReceived";
    }

    @Override // org.jivesoftware.smack.packet.Element
    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append((CharSequence) this.timestamp);
        xmlStringBuilder.closeElement("serverReceived");
        return xmlStringBuilder;
    }
}
