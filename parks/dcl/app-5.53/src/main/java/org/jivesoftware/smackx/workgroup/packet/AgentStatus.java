package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.text.Typography;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class AgentStatus implements ExtensionElement {
    public static final String ELEMENT_NAME = "agent-status";
    public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private static final SimpleDateFormat UTC_FORMAT;
    private final List<ChatInfo> currentChats = new ArrayList();
    private int maxChats = -1;
    private EntityBareJid workgroupJID;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HH:mm:ss");
        UTC_FORMAT = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0"));
    }

    AgentStatus() {
    }

    public EntityBareJid getWorkgroupJID() {
        return this.workgroupJID;
    }

    public List<ChatInfo> getCurrentChats() {
        return Collections.unmodifiableList(this.currentChats);
    }

    public int getMaxChats() {
        return this.maxChats;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT_NAME;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "http://jabber.org/protocol/workgroup";
    }

    @Override // org.jivesoftware.smack.packet.Element
    public String toXML(XmlEnvironment xmlEnvironment) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.less);
        sb.append(ELEMENT_NAME);
        sb.append(" xmlns=\"");
        sb.append("http://jabber.org/protocol/workgroup");
        sb.append('\"');
        if (this.workgroupJID != null) {
            sb.append(" jid=\"");
            sb.append((CharSequence) this.workgroupJID);
            sb.append('\"');
        }
        sb.append(Typography.greater);
        if (this.maxChats != -1) {
            sb.append("<max-chats>");
            sb.append(this.maxChats);
            sb.append("</max-chats>");
        }
        if (!this.currentChats.isEmpty()) {
            sb.append("<current-chats xmlns= \"http://jivesoftware.com/protocol/workgroup\">");
            Iterator<ChatInfo> it = this.currentChats.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toXML());
            }
            sb.append("</current-chats>");
        }
        sb.append("</");
        sb.append(getElementName());
        sb.append("> ");
        return sb.toString();
    }

    public static class ChatInfo {
        private final Date date;
        private final String email;
        private final String question;
        private final String sessionID;
        private final String userID;
        private final String username;

        public ChatInfo(String str, String str2, Date date, String str3, String str4, String str5) {
            this.sessionID = str;
            this.userID = str2;
            this.date = date;
            this.email = str3;
            this.username = str4;
            this.question = str5;
        }

        public String getSessionID() {
            return this.sessionID;
        }

        public String getUserID() {
            return this.userID;
        }

        public Date getDate() {
            return this.date;
        }

        public String getEmail() {
            return this.email;
        }

        public String getUsername() {
            return this.username;
        }

        public String getQuestion() {
            return this.question;
        }

        public String toXML() {
            StringBuilder sb = new StringBuilder();
            sb.append("<chat ");
            if (this.sessionID != null) {
                sb.append(" sessionID=\"");
                sb.append(this.sessionID);
                sb.append('\"');
            }
            if (this.userID != null) {
                sb.append(" userID=\"");
                sb.append(this.userID);
                sb.append('\"');
            }
            if (this.date != null) {
                sb.append(" startTime=\"");
                synchronized (AgentStatus.UTC_FORMAT) {
                    sb.append(AgentStatus.UTC_FORMAT.format(this.date));
                }
                sb.append('\"');
            }
            if (this.email != null) {
                sb.append(" email=\"");
                sb.append(this.email);
                sb.append('\"');
            }
            if (this.username != null) {
                sb.append(" username=\"");
                sb.append(this.username);
                sb.append('\"');
            }
            if (this.question != null) {
                sb.append(" question=\"");
                sb.append(this.question);
                sb.append('\"');
            }
            sb.append("/>");
            return sb.toString();
        }
    }

    public static class Provider extends ExtensionElementProvider<AgentStatus> {
        @Override // org.jivesoftware.smack.provider.Provider
        public AgentStatus parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            AgentStatus agentStatus = new AgentStatus();
            agentStatus.workgroupJID = ParserUtils.getBareJidAttribute(xmlPullParser);
            boolean z = false;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                if (next == XmlPullParser.Event.START_ELEMENT) {
                    if ("chat".equals(xmlPullParser.getName())) {
                        agentStatus.currentChats.add(parseChatInfo(xmlPullParser));
                    } else if ("max-chats".equals(xmlPullParser.getName())) {
                        agentStatus.maxChats = Integer.parseInt(xmlPullParser.nextText());
                    }
                } else if (next == XmlPullParser.Event.END_ELEMENT && AgentStatus.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return agentStatus;
        }

        private static ChatInfo parseChatInfo(XmlPullParser xmlPullParser) {
            String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "sessionID");
            String attributeValue2 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "userID");
            Date date = null;
            try {
                synchronized (AgentStatus.UTC_FORMAT) {
                    date = AgentStatus.UTC_FORMAT.parse(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "startTime"));
                }
            } catch (ParseException unused) {
            }
            return new ChatInfo(attributeValue, attributeValue2, date, xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "email"), xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "username"), xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "question"));
        }
    }
}
