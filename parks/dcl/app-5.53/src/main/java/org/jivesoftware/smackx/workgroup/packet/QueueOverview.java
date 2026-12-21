package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.text.Typography;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.muc.packet.MUCUser;
import org.jivesoftware.smackx.workgroup.agent.WorkgroupQueue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class QueueOverview implements ExtensionElement {
    private static final String DATE_FORMAT = "yyyyMMdd'T'HH:mm:ss";
    public static String ELEMENT_NAME = "notify-queue";
    public static String NAMESPACE = "http://jabber.org/protocol/workgroup";
    private final SimpleDateFormat dateFormat = new SimpleDateFormat(DATE_FORMAT);
    private int averageWaitTime = -1;
    private Date oldestEntry = null;
    private int userCount = -1;
    private WorkgroupQueue.Status status = null;

    QueueOverview() {
    }

    void setAverageWaitTime(int i) {
        this.averageWaitTime = i;
    }

    public int getAverageWaitTime() {
        return this.averageWaitTime;
    }

    void setOldestEntry(Date date) {
        this.oldestEntry = date;
    }

    public Date getOldestEntry() {
        return this.oldestEntry;
    }

    void setUserCount(int i) {
        this.userCount = i;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public WorkgroupQueue.Status getStatus() {
        return this.status;
    }

    void setStatus(WorkgroupQueue.Status status) {
        this.status = status;
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return ELEMENT_NAME;
    }

    @Override // org.jivesoftware.smack.packet.FullyQualifiedElement
    public String getNamespace() {
        return NAMESPACE;
    }

    @Override // org.jivesoftware.smack.packet.Element
    public String toXML(XmlEnvironment xmlEnvironment) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.less);
        sb.append(ELEMENT_NAME);
        sb.append(" xmlns=\"");
        sb.append(NAMESPACE);
        sb.append("\">");
        if (this.userCount != -1) {
            sb.append("<count>");
            sb.append(this.userCount);
            sb.append("</count>");
        }
        if (this.oldestEntry != null) {
            sb.append("<oldest>");
            sb.append(this.dateFormat.format(this.oldestEntry));
            sb.append("</oldest>");
        }
        if (this.averageWaitTime != -1) {
            sb.append("<time>");
            sb.append(this.averageWaitTime);
            sb.append("</time>");
        }
        if (this.status != null) {
            sb.append("<status>");
            sb.append(this.status);
            sb.append("</status>");
        }
        sb.append("</");
        sb.append(ELEMENT_NAME);
        sb.append(Typography.greater);
        return sb.toString();
    }

    public static class Provider extends ExtensionElementProvider<QueueOverview> {
        @Override // org.jivesoftware.smack.provider.Provider
        public QueueOverview parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws SmackParsingException.SmackTextParseException, XmlPullParserException, IOException {
            QueueOverview queueOverview = new QueueOverview();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(QueueOverview.DATE_FORMAT);
            XmlPullParser.Event next = xmlPullParser.next();
            while (true) {
                if (next == XmlPullParser.Event.END_ELEMENT && QueueOverview.ELEMENT_NAME.equals(xmlPullParser.getName())) {
                    return queueOverview;
                }
                if ("count".equals(xmlPullParser.getName())) {
                    queueOverview.setUserCount(Integer.parseInt(xmlPullParser.nextText()));
                } else if ("time".equals(xmlPullParser.getName())) {
                    queueOverview.setAverageWaitTime(Integer.parseInt(xmlPullParser.nextText()));
                } else if ("oldest".equals(xmlPullParser.getName())) {
                    try {
                        queueOverview.setOldestEntry(simpleDateFormat.parse(xmlPullParser.nextText()));
                    } catch (ParseException e) {
                        throw new SmackParsingException.SmackTextParseException(e);
                    }
                } else if (MUCUser.Status.ELEMENT.equals(xmlPullParser.getName())) {
                    queueOverview.setStatus(WorkgroupQueue.Status.fromString(xmlPullParser.nextText()));
                }
                next = xmlPullParser.next();
            }
        }
    }
}
