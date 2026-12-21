package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class AgentStatusRequest extends IQ {
    public static final String ELEMENT_NAME = "agent-status-request";
    public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private final Set<Item> agents;

    public AgentStatusRequest() {
        super(ELEMENT_NAME, "http://jabber.org/protocol/workgroup");
        this.agents = new HashSet();
    }

    public int getAgentCount() {
        return this.agents.size();
    }

    public Set<Item> getAgents() {
        return Collections.unmodifiableSet(this.agents);
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.rightAngleBracket();
        synchronized (this.agents) {
            try {
                for (Item item : this.agents) {
                    iQChildElementXmlStringBuilder.append("<agent jid=\"").append((CharSequence) item.getJID()).append("\">");
                    if (item.getName() != null) {
                        iQChildElementXmlStringBuilder.append("<name xmlns=\"http://jivesoftware.com/protocol/workgroup\">");
                        iQChildElementXmlStringBuilder.append((CharSequence) item.getName());
                        iQChildElementXmlStringBuilder.append("</name>");
                    }
                    iQChildElementXmlStringBuilder.append("</agent>");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iQChildElementXmlStringBuilder;
    }

    public static class Item {
        private final EntityBareJid jid;
        private final String name;
        private final String type;

        public Item(EntityBareJid entityBareJid, String str, String str2) {
            this.jid = entityBareJid;
            this.type = str;
            this.name = str2;
        }

        public EntityBareJid getJID() {
            return this.jid;
        }

        public String getType() {
            return this.type;
        }

        public String getName() {
            return this.name;
        }
    }

    public static class Provider extends IQProvider<AgentStatusRequest> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public AgentStatusRequest parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            AgentStatusRequest agentStatusRequest = new AgentStatusRequest();
            boolean z = false;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                if (next == XmlPullParser.Event.START_ELEMENT && "agent".equals(xmlPullParser.getName())) {
                    agentStatusRequest.agents.add(parseAgent(xmlPullParser));
                } else if (next == XmlPullParser.Event.END_ELEMENT && AgentStatusRequest.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return agentStatusRequest;
        }

        private static Item parseAgent(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            EntityBareJid bareJidAttribute = ParserUtils.getBareJidAttribute(xmlPullParser);
            String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "type");
            boolean z = false;
            String strNextText = null;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                if (next == XmlPullParser.Event.START_ELEMENT && "name".equals(xmlPullParser.getName())) {
                    strNextText = xmlPullParser.nextText();
                } else if (next == XmlPullParser.Event.END_ELEMENT && "agent".equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return new Item(bareJidAttribute, attributeValue, strNextText);
        }
    }
}
