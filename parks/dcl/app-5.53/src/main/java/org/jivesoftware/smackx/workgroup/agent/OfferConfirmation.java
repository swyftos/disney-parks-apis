package org.jivesoftware.smackx.workgroup.agent;

import java.io.IOException;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.packet.IQ;
import org.jivesoftware.smack.packet.SimpleIQ;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class OfferConfirmation extends SimpleIQ {
    private long sessionID;
    private String userJID;

    public OfferConfirmation() {
        super("offer-confirmation", "http://jabber.org/protocol/workgroup");
    }

    public String getUserJID() {
        return this.userJID;
    }

    public void setUserJID(String str) {
        this.userJID = str;
    }

    public long getSessionID() {
        return this.sessionID;
    }

    public void setSessionID(long j) {
        this.sessionID = j;
    }

    public void notifyService(XMPPConnection xMPPConnection, Jid jid, String str) throws SmackException.NotConnectedException, InterruptedException {
        xMPPConnection.sendStanza(new NotifyServicePacket(jid, str));
    }

    public static class Provider extends IQProvider<OfferConfirmation> {
        @Override // org.jivesoftware.smack.provider.IQProvider
        public OfferConfirmation parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            OfferConfirmation offerConfirmation = new OfferConfirmation();
            boolean z = false;
            while (!z) {
                xmlPullParser.next();
                XmlPullParser.Event eventType = xmlPullParser.getEventType();
                XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
                if (eventType == event && "user-jid".equals(xmlPullParser.getName())) {
                    offerConfirmation.setUserJID(xmlPullParser.nextText());
                } else if (xmlPullParser.getEventType() == event && "session-id".equals(xmlPullParser.getName())) {
                    offerConfirmation.setSessionID(Long.valueOf(xmlPullParser.nextText()).longValue());
                } else if (xmlPullParser.getEventType() == XmlPullParser.Event.END_ELEMENT && "offer-confirmation".equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return offerConfirmation;
        }
    }

    private static class NotifyServicePacket extends IQ {
        String roomName;

        NotifyServicePacket(Jid jid, String str) {
            super("offer-confirmation", "http://jabber.org/protocol/workgroup");
            setTo(jid);
            setType(IQ.Type.result);
            this.roomName = str;
        }

        @Override // org.jivesoftware.smack.packet.IQ
        protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
            iQChildElementXmlStringBuilder.attribute("roomname", this.roomName);
            iQChildElementXmlStringBuilder.setEmptyElement();
            return iQChildElementXmlStringBuilder;
        }
    }
}
