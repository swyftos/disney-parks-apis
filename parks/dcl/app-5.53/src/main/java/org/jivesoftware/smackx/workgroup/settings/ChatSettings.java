package org.jivesoftware.smackx.workgroup.settings;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.xdata.FormField;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ChatSettings extends IQ {
    public static final int BOT_SETTINGS = 2;
    public static final String ELEMENT_NAME = "chat-settings";
    public static final int IMAGE_SETTINGS = 0;
    public static final String NAMESPACE = "http://jivesoftware.com/protocol/workgroup";
    public static final int TEXT_SETTINGS = 1;
    private String key;
    private final List<ChatSetting> settings;
    private int type;

    public ChatSettings() {
        super(ELEMENT_NAME, "http://jivesoftware.com/protocol/workgroup");
        this.type = -1;
        this.settings = new ArrayList();
    }

    public ChatSettings(String str) {
        this();
        setKey(str);
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void addSetting(ChatSetting chatSetting) {
        this.settings.add(chatSetting);
    }

    public Collection<ChatSetting> getSettings() {
        return this.settings;
    }

    public ChatSetting getChatSetting(String str) {
        Collection<ChatSetting> settings = getSettings();
        if (settings == null) {
            return null;
        }
        for (ChatSetting chatSetting : settings) {
            if (chatSetting.getKey().equals(str)) {
                return chatSetting;
            }
        }
        return null;
    }

    public ChatSetting getFirstEntry() {
        if (this.settings.size() > 0) {
            return this.settings.get(0);
        }
        return null;
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        if (this.key != null) {
            iQChildElementXmlStringBuilder.append((CharSequence) (" key=\"" + this.key + "\""));
        }
        if (this.type != -1) {
            iQChildElementXmlStringBuilder.append((CharSequence) (" type=\"" + this.type + "\""));
        }
        iQChildElementXmlStringBuilder.setEmptyElement();
        return iQChildElementXmlStringBuilder;
    }

    public static class InternalProvider extends IQProvider<ChatSettings> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public ChatSettings parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            if (xmlPullParser.getEventType() != XmlPullParser.Event.START_ELEMENT) {
                throw new IllegalStateException("Parser not in proper position, or bad XML.");
            }
            ChatSettings chatSettings = new ChatSettings();
            boolean z = false;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                if (next == XmlPullParser.Event.START_ELEMENT && "chat-setting".equals(xmlPullParser.getName())) {
                    chatSettings.addSetting(parseChatSetting(xmlPullParser));
                } else if (next == XmlPullParser.Event.END_ELEMENT && ChatSettings.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return chatSettings;
        }

        private static ChatSetting parseChatSetting(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            String strNextText = null;
            String strNextText2 = null;
            int i = 0;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
                if (next == event && "key".equals(xmlPullParser.getName())) {
                    strNextText = xmlPullParser.nextText();
                } else if (next == event && FormField.Value.ELEMENT.equals(xmlPullParser.getName())) {
                    strNextText2 = xmlPullParser.nextText();
                } else if (next == event && "type".equals(xmlPullParser.getName())) {
                    i = Integer.parseInt(xmlPullParser.nextText());
                } else if (next == XmlPullParser.Event.END_ELEMENT && "chat-setting".equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return new ChatSetting(strNextText, strNextText2, i);
        }
    }
}
