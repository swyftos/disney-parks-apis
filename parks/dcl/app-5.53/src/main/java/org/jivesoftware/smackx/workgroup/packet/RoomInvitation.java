package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.XmlStringBuilder;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.jingle.element.JingleReason;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RoomInvitation implements ExtensionElement {
    public static final String ELEMENT_NAME = "invite";
    public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private Jid invitee;
    private EntityJid inviter;
    private String reason;
    private EntityBareJid room;
    private String sessionID;
    private Type type;

    public enum Type {
        user,
        queue,
        workgroup
    }

    public RoomInvitation(Type type, Jid jid, String str, String str2) {
        this.type = type;
        this.invitee = jid;
        this.sessionID = str;
        this.reason = str2;
    }

    private RoomInvitation() {
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return "invite";
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "http://jabber.org/protocol/workgroup";
    }

    public EntityJid getInviter() {
        return this.inviter;
    }

    public EntityBareJid getRoom() {
        return this.room;
    }

    public String getReason() {
        return this.reason;
    }

    public String getSessionID() {
        return this.sessionID;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public XmlStringBuilder toXML(XmlEnvironment xmlEnvironment) {
        IQ.IQChildElementXmlStringBuilder iQChildElementBuilder = getIQChildElementBuilder(new IQ.IQChildElementXmlStringBuilder(this, xmlEnvironment));
        iQChildElementBuilder.closeElement(this);
        return iQChildElementBuilder;
    }

    public IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.append(" type=\"").append((CharSequence) this.type.name()).append("\">");
        iQChildElementXmlStringBuilder.append("<session xmlns=\"http://jivesoftware.com/protocol/workgroup\" id=\"").append((CharSequence) this.sessionID).append("\"></session>");
        if (this.invitee != null) {
            iQChildElementXmlStringBuilder.append("<invitee>").append((CharSequence) this.invitee).append("</invitee>");
        }
        if (this.inviter != null) {
            iQChildElementXmlStringBuilder.append("<inviter>").append((CharSequence) this.inviter).append("</inviter>");
        }
        if (this.reason != null) {
            iQChildElementXmlStringBuilder.append("<reason>").append((CharSequence) this.reason).append("</reason>");
        }
        return iQChildElementXmlStringBuilder;
    }

    public static class RoomInvitationIQ extends IQ {
        private final RoomInvitation roomInvitation;

        public RoomInvitationIQ(RoomInvitation roomInvitation) {
            super("invite", "http://jabber.org/protocol/workgroup");
            this.roomInvitation = roomInvitation;
        }

        @Override // org.jivesoftware.smack.packet.IQ
        protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
            return this.roomInvitation.getIQChildElementBuilder(iQChildElementXmlStringBuilder);
        }
    }

    public static class Provider extends ExtensionElementProvider<RoomInvitation> {
        @Override // org.jivesoftware.smack.provider.Provider
        public RoomInvitation parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            RoomInvitation roomInvitation = new RoomInvitation();
            roomInvitation.type = Type.valueOf(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "type"));
            while (true) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == XmlPullParser.Event.START_ELEMENT) {
                    String name = xmlPullParser.getName();
                    if ("session".equals(name)) {
                        roomInvitation.sessionID = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "id");
                    } else if ("invitee".equals(name)) {
                        roomInvitation.invitee = JidCreate.from(xmlPullParser.nextText());
                    } else if ("inviter".equals(name)) {
                        roomInvitation.inviter = JidCreate.entityFrom(xmlPullParser.nextText());
                    } else if (JingleReason.ELEMENT.equals(name)) {
                        roomInvitation.reason = xmlPullParser.nextText();
                    } else if ("room".equals(name)) {
                        roomInvitation.room = JidCreate.entityBareFrom(xmlPullParser.nextText());
                    }
                } else if (xmlPullParser.getEventType() == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getDepth() == i) {
                    return roomInvitation;
                }
            }
        }
    }
}
