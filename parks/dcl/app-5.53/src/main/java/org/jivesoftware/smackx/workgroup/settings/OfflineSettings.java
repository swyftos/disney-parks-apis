package org.jivesoftware.smackx.workgroup.settings;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.SimpleIQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class OfflineSettings extends SimpleIQ {
    public static final String ELEMENT_NAME = "offline-settings";
    public static final String NAMESPACE = "http://jivesoftware.com/protocol/workgroup";
    private String emailAddress;
    private String offlineText;
    private String redirectURL;
    private String subject;

    public String getRedirectURL() {
        if (!StringUtils.isNotEmpty(this.redirectURL)) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return this.redirectURL;
    }

    public void setRedirectURL(String str) {
        this.redirectURL = str;
    }

    public String getOfflineText() {
        if (!StringUtils.isNotEmpty(this.offlineText)) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return this.offlineText;
    }

    public void setOfflineText(String str) {
        this.offlineText = str;
    }

    public String getEmailAddress() {
        if (!StringUtils.isNotEmpty(this.emailAddress)) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return this.emailAddress;
    }

    public void setEmailAddress(String str) {
        this.emailAddress = str;
    }

    public String getSubject() {
        if (!StringUtils.isNotEmpty(this.subject)) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return this.subject;
    }

    public void setSubject(String str) {
        this.subject = str;
    }

    public boolean redirects() {
        return StringUtils.isNotEmpty(getRedirectURL());
    }

    public boolean isConfigured() {
        return StringUtils.isNotEmpty(getEmailAddress()) && StringUtils.isNotEmpty(getSubject()) && StringUtils.isNotEmpty(getOfflineText());
    }

    public OfflineSettings() {
        super(ELEMENT_NAME, "http://jivesoftware.com/protocol/workgroup");
    }

    public static class InternalProvider extends IQProvider<OfflineSettings> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public OfflineSettings parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            OfflineSettings offlineSettings = new OfflineSettings();
            boolean z = false;
            String strNextText = null;
            String strNextText2 = null;
            String strNextText3 = null;
            String strNextText4 = null;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
                if (next == event && "redirectPage".equals(xmlPullParser.getName())) {
                    strNextText2 = xmlPullParser.nextText();
                } else if (next == event && Message.Subject.ELEMENT.equals(xmlPullParser.getName())) {
                    strNextText3 = xmlPullParser.nextText();
                } else if (next == event && "offlineText".equals(xmlPullParser.getName())) {
                    strNextText4 = xmlPullParser.nextText();
                } else if (next == event && "emailAddress".equals(xmlPullParser.getName())) {
                    strNextText = xmlPullParser.nextText();
                } else if (next == XmlPullParser.Event.END_ELEMENT && OfflineSettings.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            offlineSettings.setEmailAddress(strNextText);
            offlineSettings.setRedirectURL(strNextText2);
            offlineSettings.setSubject(strNextText3);
            offlineSettings.setOfflineText(strNextText4);
            return offlineSettings;
        }
    }
}
