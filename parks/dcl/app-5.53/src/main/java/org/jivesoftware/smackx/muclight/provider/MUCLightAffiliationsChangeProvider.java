package org.jivesoftware.smackx.muclight.provider;

import java.io.IOException;
import java.util.HashMap;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.muclight.MUCLightAffiliation;
import org.jivesoftware.smackx.muclight.element.MUCLightElements;
import org.jivesoftware.smackx.pubsub.Affiliation;
import org.jivesoftware.smackx.workgroup.packet.UserID;
import org.jxmpp.jid.impl.JidCreate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MUCLightAffiliationsChangeProvider extends ExtensionElementProvider<MUCLightElements.AffiliationsChangeExtension> {
    @Override // org.jivesoftware.smack.provider.Provider
    public MUCLightElements.AffiliationsChangeExtension parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        HashMap map = new HashMap();
        String strNextText = null;
        String strNextText2 = null;
        while (true) {
            XmlPullParser.Event next = xmlPullParser.next();
            if (next == XmlPullParser.Event.START_ELEMENT) {
                if (xmlPullParser.getName().equals("prev-version")) {
                    strNextText = xmlPullParser.nextText();
                }
                if (xmlPullParser.getName().equals("version")) {
                    strNextText2 = xmlPullParser.nextText();
                }
                if (xmlPullParser.getName().equals(UserID.ELEMENT_NAME)) {
                    map.put(JidCreate.from(xmlPullParser.nextText()), MUCLightAffiliation.fromString(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, Affiliation.ELEMENT)));
                }
            } else if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getDepth() == i) {
                return new MUCLightElements.AffiliationsChangeExtension(map, strNextText, strNextText2);
            }
        }
    }
}
