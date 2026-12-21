package org.jivesoftware.smackx.pubsub.provider;

import java.io.IOException;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.iot.data.element.NodeElement;
import org.jivesoftware.smackx.pubsub.Subscription;
import org.jivesoftware.smackx.xdata.FormField;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SubscriptionProvider extends ExtensionElementProvider<Subscription> {
    @Override // org.jivesoftware.smack.provider.Provider
    public Subscription parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        Jid jidAttribute = ParserUtils.getJidAttribute(xmlPullParser);
        String attributeValue = xmlPullParser.getAttributeValue(null, NodeElement.ELEMENT);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "subid");
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "subscription");
        XmlPullParser.Event next = xmlPullParser.next();
        XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
        boolean z = false;
        if (next == event && xmlPullParser.getName().equals("subscribe-options")) {
            XmlPullParser.Event next2 = xmlPullParser.next();
            if (next2 == event && xmlPullParser.getName().equals(FormField.Required.ELEMENT)) {
                z = true;
            }
            while (next2 != XmlPullParser.Event.END_ELEMENT && !xmlPullParser.getName().equals("subscribe-options")) {
                next2 = xmlPullParser.next();
            }
        }
        boolean z2 = z;
        while (xmlPullParser.getEventType() != XmlPullParser.Event.END_ELEMENT) {
            xmlPullParser.next();
        }
        return new Subscription(jidAttribute, attributeValue, attributeValue2, attributeValue3 != null ? Subscription.State.valueOf(attributeValue3) : null, z2);
    }
}
