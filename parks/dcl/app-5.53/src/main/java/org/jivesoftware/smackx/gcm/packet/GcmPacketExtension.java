package org.jivesoftware.smackx.gcm.packet;

import javax.xml.namespace.QName;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smackx.json.packet.AbstractJsonPacketExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class GcmPacketExtension extends AbstractJsonPacketExtension {
    public static final String NAMESPACE = "google:mobile:data";
    public static final String ELEMENT = "gcm";
    public static final QName QNAME = new QName(NAMESPACE, ELEMENT);

    public GcmPacketExtension(String str) {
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

    public static GcmPacketExtension from(Stanza stanza) {
        return (GcmPacketExtension) stanza.getExtension(GcmPacketExtension.class);
    }
}
