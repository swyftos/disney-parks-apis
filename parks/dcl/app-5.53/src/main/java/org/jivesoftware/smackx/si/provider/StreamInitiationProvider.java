package org.jivesoftware.smackx.si.provider;

import java.io.IOException;
import java.text.ParseException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.hashes.element.HashElement;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;
import org.jivesoftware.smackx.si.packet.StreamInitiation;
import org.jivesoftware.smackx.xdata.packet.DataForm;
import org.jivesoftware.smackx.xdata.provider.DataFormProvider;
import org.jxmpp.util.XmppDateTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class StreamInitiationProvider extends IQProvider<StreamInitiation> {
    private static final Logger LOGGER = Logger.getLogger(StreamInitiationProvider.class.getName());

    /* JADX WARN: Code duplicated, block: B:44:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.jivesoftware.smack.provider.IQProvider
    public StreamInitiation parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        String str;
        long j;
        long j2;
        Date date;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String str2 = HttpUrl.FRAGMENT_ENCODE_SET;
        String attributeValue = xmlPullParser2.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "id");
        String attributeValue2 = xmlPullParser2.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "mime-type");
        StreamInitiation streamInitiation = new StreamInitiation();
        DataFormProvider dataFormProvider = new DataFormProvider();
        DataForm dataForm = null;
        String attributeValue3 = null;
        String attributeValue4 = null;
        String attributeValue5 = null;
        String strNextText = null;
        boolean z = false;
        String attributeValue6 = null;
        while (true) {
            XmlPullParser.Event next = xmlPullParser2.next();
            if (next == XmlPullParser.Event.START_ELEMENT) {
                String name = xmlPullParser2.getName();
                String namespace = xmlPullParser2.getNamespace();
                if (name.equals(JingleFileTransferChild.ELEMENT)) {
                    attributeValue3 = xmlPullParser2.getAttributeValue(str2, "name");
                    attributeValue6 = xmlPullParser2.getAttributeValue(str2, JingleFileTransferChild.ELEM_SIZE);
                    attributeValue4 = xmlPullParser2.getAttributeValue(str2, HashElement.ELEMENT);
                    attributeValue5 = xmlPullParser2.getAttributeValue(str2, "date");
                } else if (name.equals("desc")) {
                    strNextText = xmlPullParser2.nextText();
                } else if (name.equals("range")) {
                    z = true;
                } else if (name.equals("x") && namespace.equals("jabber:x:data")) {
                    dataForm = (DataForm) dataFormProvider.parse(xmlPullParser2);
                }
            } else {
                if (next == XmlPullParser.Event.END_ELEMENT) {
                    if (xmlPullParser2.getDepth() != i) {
                        str = str2;
                        if (xmlPullParser2.getName().equals(JingleFileTransferChild.ELEMENT)) {
                            if (attributeValue6 == null || attributeValue6.trim().length() == 0) {
                                j = 0;
                            } else {
                                try {
                                    j2 = Long.parseLong(attributeValue6);
                                    attributeValue = attributeValue;
                                    attributeValue2 = attributeValue2;
                                } catch (NumberFormatException e) {
                                    Logger logger = LOGGER;
                                    Level level = Level.SEVERE;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("Failed to parse file size from ");
                                    j = 0;
                                    sb.append(0L);
                                    logger.log(level, sb.toString(), (Throwable) e);
                                    j2 = j;
                                }
                                date = new Date();
                                if (attributeValue5 != null) {
                                    try {
                                        date = XmppDateTime.parseDate(attributeValue5);
                                    } catch (ParseException unused) {
                                    }
                                }
                                StreamInitiation.File file = new StreamInitiation.File(attributeValue3, j2);
                                file.setHash(attributeValue4);
                                file.setDate(date);
                                file.setDesc(strNextText);
                                file.setRanged(z);
                                streamInitiation.setFile(file);
                            }
                            j2 = j;
                            date = new Date();
                            if (attributeValue5 != null) {
                                date = XmppDateTime.parseDate(attributeValue5);
                            }
                            StreamInitiation.File file2 = new StreamInitiation.File(attributeValue3, j2);
                            file2.setHash(attributeValue4);
                            file2.setDate(date);
                            file2.setDesc(strNextText);
                            file2.setRanged(z);
                            streamInitiation.setFile(file2);
                        }
                        str2 = str;
                        xmlPullParser2 = xmlPullParser;
                        attributeValue = attributeValue;
                        attributeValue2 = attributeValue2;
                    } else {
                        streamInitiation.setSessionID(attributeValue);
                        streamInitiation.setMimeType(attributeValue2);
                        streamInitiation.setFeatureNegotiationForm(dataForm);
                        return streamInitiation;
                    }
                }
                attributeValue = attributeValue;
                attributeValue2 = attributeValue2;
                str2 = str;
                xmlPullParser2 = xmlPullParser;
                attributeValue = attributeValue;
                attributeValue2 = attributeValue2;
            }
            str = str2;
            attributeValue = attributeValue;
            attributeValue2 = attributeValue2;
            str2 = str;
            xmlPullParser2 = xmlPullParser;
            attributeValue = attributeValue;
            attributeValue2 = attributeValue2;
        }
    }
}
