package org.jivesoftware.smackx.workgroup.settings;

import java.io.IOException;
import org.jivesoftware.smack.packet.SimpleIQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SearchSettings extends SimpleIQ {
    public static final String ELEMENT_NAME = "search-settings";
    public static final String NAMESPACE = "http://jivesoftware.com/protocol/workgroup";
    private String forumsLocation;
    private String kbLocation;

    public boolean isSearchEnabled() {
        return StringUtils.isNotEmpty(getForumsLocation()) && StringUtils.isNotEmpty(getKbLocation());
    }

    public String getForumsLocation() {
        return this.forumsLocation;
    }

    public void setForumsLocation(String str) {
        this.forumsLocation = str;
    }

    public String getKbLocation() {
        return this.kbLocation;
    }

    public void setKbLocation(String str) {
        this.kbLocation = str;
    }

    public boolean hasKB() {
        return StringUtils.isNotEmpty(getKbLocation());
    }

    public boolean hasForums() {
        return StringUtils.isNotEmpty(getForumsLocation());
    }

    public SearchSettings() {
        super(ELEMENT_NAME, "http://jivesoftware.com/protocol/workgroup");
    }

    public static class InternalProvider extends IQProvider<SearchSettings> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public SearchSettings parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            SearchSettings searchSettings = new SearchSettings();
            boolean z = false;
            String strNextText = null;
            String strNextText2 = null;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
                if (next == event && "forums".equals(xmlPullParser.getName())) {
                    strNextText = xmlPullParser.nextText();
                } else if (next == event && "kb".equals(xmlPullParser.getName())) {
                    strNextText2 = xmlPullParser.nextText();
                } else if (next == XmlPullParser.Event.END_ELEMENT && SearchSettings.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            searchSettings.setForumsLocation(strNextText);
            searchSettings.setKbLocation(strNextText2);
            return searchSettings;
        }
    }
}
