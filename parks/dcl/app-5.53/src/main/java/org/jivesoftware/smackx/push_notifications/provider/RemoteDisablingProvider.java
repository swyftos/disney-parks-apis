package org.jivesoftware.smackx.push_notifications.provider;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.iot.data.element.NodeElement;
import org.jivesoftware.smackx.privacy.packet.PrivacyItem;
import org.jivesoftware.smackx.pubsub.Affiliation;
import org.jivesoftware.smackx.push_notifications.element.PushNotificationsElements;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RemoteDisablingProvider extends ExtensionElementProvider<PushNotificationsElements.RemoteDisablingExtension> {
    @Override // org.jivesoftware.smack.provider.Provider
    public PushNotificationsElements.RemoteDisablingExtension parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        String attributeValue;
        String attributeValue2 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, NodeElement.ELEMENT);
        Jid jidFrom = null;
        while (true) {
            XmlPullParser.Event next = xmlPullParser.next();
            if (next == XmlPullParser.Event.START_ELEMENT) {
                if (xmlPullParser.getName().equals(Affiliation.ELEMENT)) {
                    jidFrom = JidCreate.from(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "jid"));
                    attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, Affiliation.ELEMENT);
                    if (attributeValue == null || !attributeValue.equals(PrivacyItem.SUBSCRIPTION_NONE)) {
                        break;
                    }
                } else {
                    continue;
                }
            } else if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getDepth() == i) {
                return new PushNotificationsElements.RemoteDisablingExtension(attributeValue2, jidFrom);
            }
        }
        throw new IOException("Invalid affiliation: " + attributeValue);
    }
}
