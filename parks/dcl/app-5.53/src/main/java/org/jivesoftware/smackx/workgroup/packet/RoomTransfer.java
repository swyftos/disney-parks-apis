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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RoomTransfer implements ExtensionElement {
    public static final String ELEMENT_NAME = "transfer";
    public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private String invitee;
    private String inviter;
    private String reason;
    private String room;
    private String sessionID;
    private Type type;

    public enum Type {
        user,
        queue,
        workgroup
    }

    public RoomTransfer(Type type, String str, String str2, String str3) {
        this.type = type;
        this.invitee = str;
        this.sessionID = str2;
        this.reason = str3;
    }

    private RoomTransfer() {
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT_NAME;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "http://jabber.org/protocol/workgroup";
    }

    public String getInviter() {
        return this.inviter;
    }

    public String getRoom() {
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

    public static class RoomTransferIQ extends IQ {
        private final RoomTransfer roomTransfer;

        public RoomTransferIQ(RoomTransfer roomTransfer) {
            super(RoomTransfer.ELEMENT_NAME, "http://jabber.org/protocol/workgroup");
            this.roomTransfer = roomTransfer;
        }

        @Override // org.jivesoftware.smack.packet.IQ
        protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
            return this.roomTransfer.getIQChildElementBuilder(iQChildElementXmlStringBuilder);
        }
    }

    public static class Provider extends ExtensionElementProvider<RoomTransfer> {
        @Override // org.jivesoftware.smack.provider.Provider
        public RoomTransfer parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            RoomTransfer roomTransfer = new RoomTransfer();
            roomTransfer.type = Type.valueOf(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "type"));
            while (true) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == XmlPullParser.Event.START_ELEMENT) {
                    String name = xmlPullParser.getName();
                    if ("session".equals(name)) {
                        roomTransfer.sessionID = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "id");
                    } else if ("invitee".equals(name)) {
                        roomTransfer.invitee = xmlPullParser.nextText();
                    } else if ("inviter".equals(name)) {
                        roomTransfer.inviter = xmlPullParser.nextText();
                    } else if (JingleReason.ELEMENT.equals(name)) {
                        roomTransfer.reason = xmlPullParser.nextText();
                    } else if ("room".equals(name)) {
                        roomTransfer.room = xmlPullParser.nextText();
                    }
                } else if (xmlPullParser.getEventType() == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getDepth() == i) {
                    return roomTransfer;
                }
            }
        }
    }
}
