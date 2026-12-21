package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    public String getNamespace() {
        return "com.disney.cruise";
    }

    public String getElementName() {
        return "serverReceived";
    }

    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append(this.timestamp);
        xmlStringBuilder.closeElement("serverReceived");
        return xmlStringBuilder;
    }
}
