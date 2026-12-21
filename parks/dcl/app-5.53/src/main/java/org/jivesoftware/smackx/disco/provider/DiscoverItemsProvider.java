package org.jivesoftware.smackx.disco.provider;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.disco.packet.DiscoverItems;
import org.jivesoftware.smackx.iot.data.element.NodeElement;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class DiscoverItemsProvider extends IQProvider<DiscoverItems> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public DiscoverItems parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        DiscoverItems discoverItems = new DiscoverItems();
        discoverItems.setNode(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, NodeElement.ELEMENT));
        boolean z = false;
        Jid jidAttribute = null;
        String attributeValue = HttpUrl.FRAGMENT_ENCODE_SET;
        String attributeValue2 = attributeValue;
        String attributeValue3 = attributeValue2;
        while (!z) {
            XmlPullParser.Event next = xmlPullParser.next();
            if (next == XmlPullParser.Event.START_ELEMENT && "item".equals(xmlPullParser.getName())) {
                jidAttribute = ParserUtils.getJidAttribute(xmlPullParser);
                attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "name");
                attributeValue2 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, NodeElement.ELEMENT);
                attributeValue3 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "action");
            } else {
                XmlPullParser.Event event = XmlPullParser.Event.END_ELEMENT;
                if (next == event && "item".equals(xmlPullParser.getName())) {
                    DiscoverItems.Item item = new DiscoverItems.Item(jidAttribute);
                    item.setName(attributeValue);
                    item.setNode(attributeValue2);
                    item.setAction(attributeValue3);
                    discoverItems.addItem(item);
                } else if (next == event && "query".equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
        }
        return discoverItems;
    }
}
