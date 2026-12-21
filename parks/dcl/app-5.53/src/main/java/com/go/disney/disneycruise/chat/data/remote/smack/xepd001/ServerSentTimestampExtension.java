package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.XmlStringBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    public String getNamespace() {
        return "com.disney.cruise";
    }

    public String getElementName() {
        return "serverSent";
    }

    public CharSequence toXML(XmlEnvironment xmlEnvironment) {
        XmlStringBuilder xmlStringBuilder = new XmlStringBuilder(this, xmlEnvironment);
        xmlStringBuilder.rightAngleBracket();
        xmlStringBuilder.append(this.timestamp);
        xmlStringBuilder.closeElement("serverSent");
        return xmlStringBuilder;
    }
}
