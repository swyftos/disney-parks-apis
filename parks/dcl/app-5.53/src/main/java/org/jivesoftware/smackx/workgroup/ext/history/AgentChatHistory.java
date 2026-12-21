package org.jivesoftware.smackx.workgroup.ext.history;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class AgentChatHistory extends IQ {
    public static final String ELEMENT_NAME = "chat-sessions";
    public static final String NAMESPACE = "http://jivesoftware.com/protocol/workgroup";
    private final List<AgentChatSession> agentChatSessions;
    private EntityBareJid agentJID;
    private int maxSessions;
    private long startDate;

    public AgentChatHistory(EntityBareJid entityBareJid, int i, Date date) {
        this();
        this.agentJID = entityBareJid;
        this.maxSessions = i;
        this.startDate = date.getTime();
    }

    public AgentChatHistory(EntityBareJid entityBareJid, int i) {
        this();
        this.agentJID = entityBareJid;
        this.maxSessions = i;
        this.startDate = 0L;
    }

    public AgentChatHistory() {
        super(ELEMENT_NAME, "http://jivesoftware.com/protocol/workgroup");
        this.agentChatSessions = new ArrayList();
    }

    public void addChatSession(AgentChatSession agentChatSession) {
        this.agentChatSessions.add(agentChatSession);
    }

    public Collection<AgentChatSession> getAgentChatSessions() {
        return this.agentChatSessions;
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.append((CharSequence) (" agentJID=\"" + ((Object) this.agentJID) + "\""));
        iQChildElementXmlStringBuilder.append((CharSequence) (" maxSessions=\"" + this.maxSessions + "\""));
        iQChildElementXmlStringBuilder.append((CharSequence) (" startDate=\"" + this.startDate + "\""));
        iQChildElementXmlStringBuilder.setEmptyElement();
        return iQChildElementXmlStringBuilder;
    }

    public static class InternalProvider extends IQProvider<AgentChatHistory> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public AgentChatHistory parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            if (xmlPullParser.getEventType() != XmlPullParser.Event.START_ELEMENT) {
                throw new IllegalStateException("Parser not in proper position, or bad XML.");
            }
            AgentChatHistory agentChatHistory = new AgentChatHistory();
            boolean z = false;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                if (next == XmlPullParser.Event.START_ELEMENT && "chat-session".equals(xmlPullParser.getName())) {
                    agentChatHistory.addChatSession(parseChatSetting(xmlPullParser));
                } else if (next == XmlPullParser.Event.END_ELEMENT && AgentChatHistory.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return agentChatHistory;
        }

        private static AgentChatSession parseChatSetting(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            String strNextText = null;
            String strNextText2 = null;
            String strNextText3 = null;
            String strNextText4 = null;
            long jLongValue = 0;
            Date date = null;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
                if (next == event && "date".equals(xmlPullParser.getName())) {
                    date = new Date(Long.valueOf(xmlPullParser.nextText()).longValue());
                } else if (next == event && "duration".equals(xmlPullParser.getName())) {
                    jLongValue = Long.valueOf(xmlPullParser.nextText()).longValue();
                } else if (next == event && "visitorsName".equals(xmlPullParser.getName())) {
                    strNextText = xmlPullParser.nextText();
                } else if (next == event && "visitorsEmail".equals(xmlPullParser.getName())) {
                    strNextText2 = xmlPullParser.nextText();
                } else if (next == event && "sessionID".equals(xmlPullParser.getName())) {
                    strNextText3 = xmlPullParser.nextText();
                } else if (next == event && "question".equals(xmlPullParser.getName())) {
                    strNextText4 = xmlPullParser.nextText();
                } else if (next == XmlPullParser.Event.END_ELEMENT && "chat-session".equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return new AgentChatSession(date, jLongValue, strNextText, strNextText2, strNextText3, strNextText4);
        }
    }
}
