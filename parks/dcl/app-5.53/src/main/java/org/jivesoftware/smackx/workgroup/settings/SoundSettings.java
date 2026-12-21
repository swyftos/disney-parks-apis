package org.jivesoftware.smackx.workgroup.settings;

import java.io.IOException;
import org.jivesoftware.smack.packet.SimpleIQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.stringencoder.Base64;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SoundSettings extends SimpleIQ {
    public static final String ELEMENT_NAME = "sound-settings";
    public static final String NAMESPACE = "http://jivesoftware.com/protocol/workgroup";
    private String incomingSound;
    private String outgoingSound;

    public void setOutgoingSound(String str) {
        this.outgoingSound = str;
    }

    public void setIncomingSound(String str) {
        this.incomingSound = str;
    }

    public byte[] getIncomingSoundBytes() {
        return Base64.decode(this.incomingSound);
    }

    public byte[] getOutgoingSoundBytes() {
        return Base64.decode(this.outgoingSound);
    }

    public SoundSettings() {
        super(ELEMENT_NAME, "http://jivesoftware.com/protocol/workgroup");
    }

    public static class InternalProvider extends IQProvider<SoundSettings> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public SoundSettings parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            SoundSettings soundSettings = new SoundSettings();
            boolean z = false;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
                if (next == event && "outgoingSound".equals(xmlPullParser.getName())) {
                    soundSettings.setOutgoingSound(xmlPullParser.nextText());
                } else if (next == event && "incomingSound".equals(xmlPullParser.getName())) {
                    soundSettings.setIncomingSound(xmlPullParser.nextText());
                } else if (next == XmlPullParser.Event.END_ELEMENT && SoundSettings.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return soundSettings;
        }
    }
}
