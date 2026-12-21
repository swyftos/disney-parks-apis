package org.jivesoftware.smackx.iot.discovery.provider;

import java.io.IOException;
import java.util.ArrayList;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.iot.discovery.element.IoTRegister;
import org.jivesoftware.smackx.iot.discovery.element.Tag;
import org.jivesoftware.smackx.iot.element.NodeInfo;
import org.jivesoftware.smackx.iot.parser.NodeInfoParser;
import org.jivesoftware.smackx.xdata.FormField;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class IoTRegisterProvider extends IQProvider<IoTRegister> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public IoTRegister parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        Tag.Type type;
        boolean booleanAttribute = ParserUtils.getBooleanAttribute(xmlPullParser, "selfOwned", false);
        NodeInfo nodeInfo = NodeInfoParser.parse(xmlPullParser);
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.getDepth() != i) {
            if (xmlPullParser.next() == XmlPullParser.Event.START_ELEMENT) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (!name.equals("num")) {
                    type = !name.equals("str") ? null : Tag.Type.str;
                } else {
                    type = Tag.Type.num;
                }
                if (type != null) {
                    arrayList.add(new Tag(xmlPullParser.getAttributeValue(null, "name"), type, xmlPullParser.getAttributeValue(null, FormField.Value.ELEMENT)));
                }
            }
        }
        return new IoTRegister(arrayList, nodeInfo, booleanAttribute);
    }
}
