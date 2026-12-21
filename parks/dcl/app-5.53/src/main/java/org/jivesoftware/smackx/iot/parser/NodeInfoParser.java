package org.jivesoftware.smackx.iot.parser;

import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.iot.element.NodeInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class NodeInfoParser {
    public static NodeInfo parse(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "nodeId");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "sourceId");
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "cacheType");
        if (StringUtils.isNullOrEmpty(attributeValue) && StringUtils.isNullOrEmpty(attributeValue2) && StringUtils.isNullOrEmpty(attributeValue3)) {
            return NodeInfo.EMPTY;
        }
        return new NodeInfo(attributeValue, attributeValue2, attributeValue3);
    }
}
