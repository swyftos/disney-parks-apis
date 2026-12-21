package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.jingle.element.JingleReason;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class OfferRevokeProvider extends IQProvider<IQ> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public OfferRevokePacket parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        Jid jidAttribute = ParserUtils.getJidAttribute(xmlPullParser);
        String strNextText = null;
        Jid jidAttribute2 = jidAttribute;
        boolean z = false;
        String attributeValue = null;
        while (!z) {
            XmlPullParser.Event next = xmlPullParser.next();
            XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
            if (next == event && xmlPullParser.getName().equals(JingleReason.ELEMENT)) {
                strNextText = xmlPullParser.nextText();
            } else if (next == event && xmlPullParser.getName().equals("session")) {
                attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "id");
            } else if (next == event && xmlPullParser.getName().equals(UserID.ELEMENT_NAME)) {
                jidAttribute2 = ParserUtils.getJidAttribute(xmlPullParser, "id");
            } else if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getName().equals(OfferRevokePacket.ELEMENT)) {
                z = true;
            }
        }
        return new OfferRevokePacket(jidAttribute, jidAttribute2, strNextText, attributeValue);
    }

    public static class OfferRevokePacket extends IQ {
        public static final String ELEMENT = "offer-revoke";
        public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
        private final String reason;
        private final String sessionID;
        private final Jid userID;
        private final Jid userJID;

        public OfferRevokePacket(Jid jid, Jid jid2, String str, String str2) {
            super(ELEMENT, "http://jabber.org/protocol/workgroup");
            this.userJID = jid;
            this.userID = jid2;
            this.reason = str;
            this.sessionID = str2;
        }

        public Jid getUserJID() {
            return this.userJID;
        }

        public Jid getUserID() {
            return this.userID;
        }

        public String getReason() {
            return this.reason;
        }

        public String getSessionID() {
            return this.sessionID;
        }

        @Override // org.jivesoftware.smack.packet.IQ
        protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
            iQChildElementXmlStringBuilder.append(" jid=\"").append((CharSequence) this.userID).append("\">");
            if (this.reason != null) {
                iQChildElementXmlStringBuilder.append("<reason>").append((CharSequence) this.reason).append("</reason>");
            }
            String str = this.sessionID;
            if (str != null) {
                iQChildElementXmlStringBuilder.append(new SessionID(str).toXML());
            }
            Jid jid = this.userID;
            if (jid != null) {
                iQChildElementXmlStringBuilder.append(new UserID(jid).toXML());
            }
            return iQChildElementXmlStringBuilder;
        }
    }
}
