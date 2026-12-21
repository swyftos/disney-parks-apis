package org.jivesoftware.smackx.json.packet;

import javax.xml.namespace.QName;
import org.jivesoftware.smack.packet.Stanza;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JsonPacketExtension extends AbstractJsonPacketExtension {
    public static final String NAMESPACE = "urn:xmpp:json:0";
    public static final String ELEMENT = "json";
    public static final QName QNAME = new QName(NAMESPACE, ELEMENT);

    public JsonPacketExtension(String str) {
        super(str);
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return NAMESPACE;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT;
    }

    public static JsonPacketExtension from(Stanza stanza) {
        return (JsonPacketExtension) stanza.getExtension(JsonPacketExtension.class);
    }
}
