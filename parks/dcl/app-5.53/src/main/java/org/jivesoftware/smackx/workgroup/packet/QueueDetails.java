package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.text.Typography;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.workgroup.QueueUser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class QueueDetails implements ExtensionElement {
    private static final String DATE_FORMAT = "yyyyMMdd'T'HH:mm:ss";
    public static final String ELEMENT_NAME = "notify-queue-details";
    private static final Logger LOGGER = Logger.getLogger(QueueDetails.class.getName());
    public static final String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private final SimpleDateFormat dateFormat = new SimpleDateFormat(DATE_FORMAT);
    private final Set<QueueUser> users = new HashSet();

    public int getUserCount() {
        return this.users.size();
    }

    public Set<QueueUser> getUsers() {
        Set<QueueUser> set;
        synchronized (this.users) {
            set = this.users;
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUser(QueueUser queueUser) {
        synchronized (this.users) {
            this.users.add(queueUser);
        }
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
        sb.append("\">");
        synchronized (this.users) {
            try {
                for (QueueUser queueUser : this.users) {
                    int queuePosition = queueUser.getQueuePosition();
                    int estimatedRemainingTime = queueUser.getEstimatedRemainingTime();
                    Date queueJoinTimestamp = queueUser.getQueueJoinTimestamp();
                    sb.append("<user jid=\"");
                    sb.append(queueUser.getUserID());
                    sb.append("\">");
                    if (queuePosition != -1) {
                        sb.append("<position>");
                        sb.append(queuePosition);
                        sb.append("</position>");
                    }
                    if (estimatedRemainingTime != -1) {
                        sb.append("<time>");
                        sb.append(estimatedRemainingTime);
                        sb.append("</time>");
                    }
                    if (queueJoinTimestamp != null) {
                        sb.append("<join-time>");
                        sb.append(this.dateFormat.format(queueJoinTimestamp));
                        sb.append("</join-time>");
                    }
                    sb.append("</user>");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append("</");
        sb.append(ELEMENT_NAME);
        sb.append(Typography.greater);
        return sb.toString();
    }

    public static class Provider extends ExtensionElementProvider<QueueDetails> {
        @Override // org.jivesoftware.smack.provider.Provider
        public QueueDetails parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws SmackParsingException.SmackTextParseException, XmlPullParserException, IOException, ParseException {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(QueueDetails.DATE_FORMAT);
            QueueDetails queueDetails = new QueueDetails();
            XmlPullParser.Event eventType = xmlPullParser.getEventType();
            while (eventType != XmlPullParser.Event.END_ELEMENT && QueueDetails.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                eventType = xmlPullParser.next();
                while (eventType == XmlPullParser.Event.START_ELEMENT && UserID.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "jid");
                    XmlPullParser.Event next = xmlPullParser.next();
                    int i2 = -1;
                    Date date = null;
                    int i3 = -1;
                    while (true) {
                        if (next != XmlPullParser.Event.END_ELEMENT || !UserID.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                            if ("position".equals(xmlPullParser.getName())) {
                                i2 = Integer.parseInt(xmlPullParser.nextText());
                            } else if ("time".equals(xmlPullParser.getName())) {
                                i3 = Integer.parseInt(xmlPullParser.nextText());
                            } else if ("join-time".equals(xmlPullParser.getName())) {
                                try {
                                    date = simpleDateFormat.parse(xmlPullParser.nextText());
                                } catch (ParseException e) {
                                    throw new SmackParsingException.SmackTextParseException(e);
                                }
                            } else if (xmlPullParser.getName().equals("waitTime")) {
                                try {
                                    QueueDetails.LOGGER.fine(simpleDateFormat.parse(xmlPullParser.nextText()).toString());
                                } catch (ParseException e2) {
                                    throw new SmackParsingException.SmackTextParseException(e2);
                                }
                            } else {
                                continue;
                            }
                            next = xmlPullParser.next();
                        }
                    }
                    queueDetails.addUser(new QueueUser(attributeValue, i2, i3, date));
                    eventType = xmlPullParser.next();
                }
            }
            return queueDetails;
        }
    }
}
