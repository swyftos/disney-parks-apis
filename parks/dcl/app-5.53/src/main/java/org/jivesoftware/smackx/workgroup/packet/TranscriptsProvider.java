package org.jivesoftware.smackx.workgroup.packet;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class TranscriptsProvider extends IQProvider<Transcripts> {
    private static final SimpleDateFormat UTC_FORMAT;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HH:mm:ss");
        UTC_FORMAT = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0"));
    }

    @Override // org.jivesoftware.smack.provider.IQProvider
    public Transcripts parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        Jid jidAttribute = ParserUtils.getJidAttribute(xmlPullParser, "userID");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        while (!z) {
            XmlPullParser.Event next = xmlPullParser.next();
            if (next == XmlPullParser.Event.START_ELEMENT) {
                if (xmlPullParser.getName().equals("transcript")) {
                    arrayList.add(parseSummary(xmlPullParser));
                }
            } else if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getName().equals("transcripts")) {
                z = true;
            }
        }
        return new Transcripts(jidAttribute, arrayList);
    }

    private static Transcripts.TranscriptSummary parseSummary(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "sessionID");
        List<Transcripts.AgentDetail> arrayList = new ArrayList<>();
        Date date = null;
        boolean z = false;
        Date date2 = null;
        while (!z) {
            XmlPullParser.Event next = xmlPullParser.next();
            if (next == XmlPullParser.Event.START_ELEMENT) {
                if (xmlPullParser.getName().equals("joinTime")) {
                    try {
                        SimpleDateFormat simpleDateFormat = UTC_FORMAT;
                        synchronized (simpleDateFormat) {
                            date = simpleDateFormat.parse(xmlPullParser.nextText());
                        }
                    } catch (ParseException unused) {
                    }
                } else if (xmlPullParser.getName().equals("leftTime")) {
                    SimpleDateFormat simpleDateFormat2 = UTC_FORMAT;
                    synchronized (simpleDateFormat2) {
                        date2 = simpleDateFormat2.parse(xmlPullParser.nextText());
                    }
                } else if (xmlPullParser.getName().equals("agents")) {
                    arrayList = parseAgents(xmlPullParser);
                }
            } else if (next == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getName().equals("transcript")) {
                z = true;
            }
        }
        return new Transcripts.TranscriptSummary(attributeValue, date, date2, arrayList);
    }

    private static List<Transcripts.AgentDetail> parseAgents(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        while (true) {
            String strNextText = null;
            Date date = null;
            Date date2 = null;
            while (!z) {
                XmlPullParser.Event next = xmlPullParser.next();
                if (next == XmlPullParser.Event.START_ELEMENT) {
                    if (xmlPullParser.getName().equals("agentJID")) {
                        strNextText = xmlPullParser.nextText();
                    } else if (xmlPullParser.getName().equals("joinTime")) {
                        try {
                            SimpleDateFormat simpleDateFormat = UTC_FORMAT;
                            synchronized (simpleDateFormat) {
                                date = simpleDateFormat.parse(xmlPullParser.nextText());
                            }
                        } catch (ParseException unused) {
                        }
                    } else if (xmlPullParser.getName().equals("leftTime")) {
                        SimpleDateFormat simpleDateFormat2 = UTC_FORMAT;
                        synchronized (simpleDateFormat2) {
                            date2 = simpleDateFormat2.parse(xmlPullParser.nextText());
                        }
                    } else if (xmlPullParser.getName().equals("agent")) {
                    }
                } else if (next == XmlPullParser.Event.END_ELEMENT) {
                    if (xmlPullParser.getName().equals("agents")) {
                        z = true;
                    } else if (xmlPullParser.getName().equals("agent")) {
                        arrayList.add(new Transcripts.AgentDetail(strNextText, date, date2));
                    }
                }
            }
            return arrayList;
        }
    }
}
