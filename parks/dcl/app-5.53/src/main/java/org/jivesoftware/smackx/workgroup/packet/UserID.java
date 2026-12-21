package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import kotlin.text.Typography;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class UserID implements ExtensionElement {
    public static final String ELEMENT_NAME = "user";
    public static final String NAMESPACE = "http://jivesoftware.com/protocol/workgroup";
    private final Jid userID;

    public UserID(Jid jid) {
        this.userID = jid;
    }

    public Jid getUserID() {
        return this.userID;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT_NAME;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "http://jivesoftware.com/protocol/workgroup";
    }

    @Override // org.jivesoftware.smack.packet.Element
    public String toXML(XmlEnvironment xmlEnvironment) {
        return Typography.less + ELEMENT_NAME + " xmlns=\"http://jivesoftware.com/protocol/workgroup\" id=\"" + ((CharSequence) getUserID()) + "\"/>";
    }

    public static class Provider extends ExtensionElementProvider<UserID> {
        @Override // org.jivesoftware.smack.provider.Provider
        public UserID parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            Jid jidAttribute = ParserUtils.getJidAttribute(xmlPullParser, "id");
            xmlPullParser.next();
            return new UserID(jidAttribute);
        }
    }
}
