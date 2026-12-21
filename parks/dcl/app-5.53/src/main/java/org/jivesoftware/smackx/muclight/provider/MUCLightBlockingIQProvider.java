package org.jivesoftware.smackx.muclight.provider;

import java.io.IOException;
import java.util.HashMap;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.muclight.element.MUCLightBlockingIQ;
import org.jivesoftware.smackx.workgroup.packet.UserID;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MUCLightBlockingIQProvider extends IQProvider<MUCLightBlockingIQ> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public MUCLightBlockingIQ parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        HashMap<Jid, Boolean> blocking = null;
        HashMap<Jid, Boolean> blocking2 = null;
        while (true) {
            XmlPullParser.Event next = xmlPullParser.next();
            if (next == XmlPullParser.Event.START_ELEMENT) {
                if (xmlPullParser.getName().equals("room")) {
                    blocking = parseBlocking(xmlPullParser, blocking);
                }
                if (xmlPullParser.getName().equals(UserID.ELEMENT_NAME)) {
                    blocking2 = parseBlocking(xmlPullParser, blocking2);
                }
            } else if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getDepth() == i) {
                MUCLightBlockingIQ mUCLightBlockingIQ = new MUCLightBlockingIQ(blocking, blocking2);
                mUCLightBlockingIQ.setType(IQ.Type.result);
                return mUCLightBlockingIQ;
            }
        }
    }

    private static HashMap<Jid, Boolean> parseBlocking(XmlPullParser xmlPullParser, HashMap<Jid, Boolean> map) throws XmlPullParserException, IOException {
        if (map == null) {
            map = new HashMap<>();
        }
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "action");
        if (attributeValue.equals("deny")) {
            map.put(JidCreate.from(xmlPullParser.nextText()), Boolean.FALSE);
            return map;
        }
        if (attributeValue.equals("allow")) {
            map.put(JidCreate.from(xmlPullParser.nextText()), Boolean.TRUE);
        }
        return map;
    }
}
