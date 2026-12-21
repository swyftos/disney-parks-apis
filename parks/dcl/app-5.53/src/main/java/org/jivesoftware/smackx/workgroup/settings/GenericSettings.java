package org.jivesoftware.smackx.workgroup.settings;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.Typography;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class GenericSettings extends IQ {
    public static final String ELEMENT_NAME = "generic-metadata";
    public static final String NAMESPACE = "http://jivesoftware.com/protocol/workgroup";
    private Map<String, String> map;
    private String query;

    public String getQuery() {
        return this.query;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public Map<String, String> getMap() {
        return this.map;
    }

    public void setMap(Map<String, String> map) {
        this.map = map;
    }

    public GenericSettings() {
        super(ELEMENT_NAME, "http://jivesoftware.com/protocol/workgroup");
        this.map = new HashMap();
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.append(Typography.greater);
        if (StringUtils.isNotEmpty(getQuery())) {
            iQChildElementXmlStringBuilder.append((CharSequence) ("<query>" + getQuery() + "</query>"));
        }
        return iQChildElementXmlStringBuilder;
    }

    public static class InternalProvider extends IQProvider<GenericSettings> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public GenericSettings parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            GenericSettings genericSettings = new GenericSettings();
            boolean z = false;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                if (next == XmlPullParser.Event.START_ELEMENT && "entry".equals(xmlPullParser.getName())) {
                    xmlPullParser.next();
                    String strNextText = xmlPullParser.nextText();
                    xmlPullParser.next();
                    genericSettings.getMap().put(strNextText, xmlPullParser.nextText());
                } else if (next == XmlPullParser.Event.END_ELEMENT && GenericSettings.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return genericSettings;
        }
    }
}
