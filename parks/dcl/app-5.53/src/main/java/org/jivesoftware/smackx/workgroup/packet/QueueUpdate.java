package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import javax.xml.namespace.QName;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class QueueUpdate implements ExtensionElement {
    public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private final int position;
    private final int remainingTime;
    public static final String ELEMENT_NAME = "queue-status";
    public static final QName QNAME = new QName("http://jabber.org/protocol/workgroup", ELEMENT_NAME);

    public QueueUpdate(int i, int i2) {
        this.position = i;
        this.remainingTime = i2;
    }

    public int getPosition() {
        return this.position;
    }

    public int getRemaingTime() {
        return this.remainingTime;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public String toXML(XmlEnvironment xmlEnvironment) {
        StringBuilder sb = new StringBuilder();
        sb.append("<queue-status xmlns=\"http://jabber.org/protocol/workgroup\">");
        if (this.position != -1) {
            sb.append("<position>");
            sb.append(this.position);
            sb.append("</position>");
        }
        if (this.remainingTime != -1) {
            sb.append("<time>");
            sb.append(this.remainingTime);
            sb.append("</time>");
        }
        sb.append("</queue-status>");
        return sb.toString();
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT_NAME;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return "http://jabber.org/protocol/workgroup";
    }

    public static class Provider extends ExtensionElementProvider<QueueUpdate> {
        @Override // org.jivesoftware.smack.provider.Provider
        public QueueUpdate parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
            boolean z = false;
            int i2 = -1;
            int i3 = -1;
            while (!z) {
                xmlPullParser.next();
                XmlPullParser.Event eventType = xmlPullParser.getEventType();
                XmlPullParser.Event event = XmlPullParser.Event.START_ELEMENT;
                if (eventType == event && "position".equals(xmlPullParser.getName())) {
                    i2 = Integer.parseInt(xmlPullParser.nextText());
                } else if (xmlPullParser.getEventType() == event && "time".equals(xmlPullParser.getName())) {
                    i3 = Integer.parseInt(xmlPullParser.nextText());
                } else if (xmlPullParser.getEventType() == XmlPullParser.Event.END_ELEMENT && QueueUpdate.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    z = true;
                }
            }
            return new QueueUpdate(i2, i3);
        }
    }
}
