package org.jivesoftware.smackx.workgroup.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.workgroup.MetaData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MetaDataUtils {
    public static Map<String, List<String>> parseMetaData(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == XmlPullParser.Event.START_ELEMENT && xmlPullParser.getName().equals(MetaData.ELEMENT_NAME) && xmlPullParser.getNamespace().equals("http://jivesoftware.com/protocol/workgroup")) {
            Hashtable hashtable = new Hashtable();
            XmlPullParser.Event next = xmlPullParser.next();
            while (true) {
                if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getName().equals(MetaData.ELEMENT_NAME)) {
                    return hashtable;
                }
                String attributeValue = xmlPullParser.getAttributeValue(0);
                String strNextText = xmlPullParser.nextText();
                if (hashtable.containsKey(attributeValue)) {
                    ((List) hashtable.get(attributeValue)).add(strNextText);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strNextText);
                    hashtable.put(attributeValue, arrayList);
                }
                next = xmlPullParser.next();
            }
        } else {
            return Collections.EMPTY_MAP;
        }
    }

    public static String serializeMetaData(Map<String, List<String>> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null && map.size() > 0) {
            sb.append("<metadata xmlns=\"http://jivesoftware.com/protocol/workgroup\">");
            for (String str : map.keySet()) {
                for (String str2 : map.get(str)) {
                    sb.append("<value name=\"");
                    sb.append(str);
                    sb.append("\">");
                    sb.append(StringUtils.escapeForXmlText(str2));
                    sb.append("</value>");
                }
            }
            sb.append("</metadata>");
        }
        return sb.toString();
    }
}
