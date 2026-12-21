package org.jivesoftware.smackx.disco.provider;

import java.io.IOException;
import org.jivesoftware.smack.packet.IqData;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.AbstractC0065IqProvider;
import org.jivesoftware.smack.util.PacketParserUtils;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.disco.packet.DiscoverInfo;
import org.jivesoftware.smackx.disco.packet.DiscoverInfoBuilder;
import org.jivesoftware.smackx.iot.data.element.NodeElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class DiscoverInfoProvider extends AbstractC0065IqProvider<DiscoverInfo> {
    @Override // org.jivesoftware.smack.provider.AbstractC0065IqProvider
    public DiscoverInfo parse(XmlPullParser xmlPullParser, int i, IqData iqData, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        DiscoverInfoBuilder discoverInfoBuilderBuilder = DiscoverInfo.builder(iqData);
        discoverInfoBuilderBuilder.setNode(xmlPullParser.getAttributeValue(NodeElement.ELEMENT));
        while (true) {
            XmlPullParser.Event next = xmlPullParser.next();
            if (next == XmlPullParser.Event.START_ELEMENT) {
                String name = xmlPullParser.getName();
                if (xmlPullParser.getNamespace().equals(DiscoverInfo.NAMESPACE)) {
                    name.getClass();
                    if (name.equals("feature")) {
                        discoverInfoBuilderBuilder.addFeature(xmlPullParser.getAttributeValue("var"));
                    } else if (name.equals("identity")) {
                        discoverInfoBuilderBuilder.addIdentity(new DiscoverInfo.Identity(xmlPullParser.getAttributeValue("category"), xmlPullParser.getAttributeValue("type"), xmlPullParser.getAttributeValue("name"), ParserUtils.getXmlLang(xmlPullParser)));
                    }
                } else {
                    PacketParserUtils.addExtensionElement(discoverInfoBuilderBuilder, xmlPullParser, xmlEnvironment);
                }
            } else if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getDepth() == i) {
                return discoverInfoBuilderBuilder.buildWithoutValidiation();
            }
        }
    }
}
