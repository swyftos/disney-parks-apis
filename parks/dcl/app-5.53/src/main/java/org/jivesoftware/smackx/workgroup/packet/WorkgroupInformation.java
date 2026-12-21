package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import kotlin.text.Typography;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class WorkgroupInformation implements ExtensionElement {
    public static final String ELEMENT_NAME = "workgroup";
    public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private final EntityBareJid workgroupJID;

    public WorkgroupInformation(EntityBareJid entityBareJid) {
        this.workgroupJID = entityBareJid;
    }

    public EntityBareJid getWorkgroupJID() {
        return this.workgroupJID;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT_NAME;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "http://jabber.org/protocol/workgroup";
    }

    @Override // org.jivesoftware.smack.packet.Element
    public String toXML(XmlEnvironment xmlEnvironment) {
        return Typography.less + ELEMENT_NAME + " jid=\"" + ((CharSequence) getWorkgroupJID()) + "\" xmlns=\"http://jabber.org/protocol/workgroup\" />";
    }

    public static class Provider extends ExtensionElementProvider<WorkgroupInformation> {
        @Override // org.jivesoftware.smack.provider.Provider
        public WorkgroupInformation parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            EntityBareJid bareJidAttribute = ParserUtils.getBareJidAttribute(xmlPullParser);
            xmlPullParser.next();
            return new WorkgroupInformation(bareJidAttribute);
        }
    }
}
