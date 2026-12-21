package org.jivesoftware.smackx.bytestreams.ibb.provider;

import java.io.IOException;
import java.util.Locale;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.bytestreams.ibb.InBandBytestreamManager;
import org.jivesoftware.smackx.bytestreams.ibb.packet.Open;
import org.jivesoftware.smackx.jingle.transports.jingle_ibb.element.JingleIBBTransport;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class OpenIQProvider extends IQProvider<Open> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public Open parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        InBandBytestreamManager.StanzaType stanzaTypeValueOf;
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "sid");
        int i2 = Integer.parseInt(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, JingleIBBTransport.ATTR_BLOCK_SIZE));
        String attributeValue2 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "stanza");
        if (attributeValue2 == null) {
            stanzaTypeValueOf = InBandBytestreamManager.StanzaType.IQ;
        } else {
            stanzaTypeValueOf = InBandBytestreamManager.StanzaType.valueOf(attributeValue2.toUpperCase(Locale.US));
        }
        xmlPullParser.next();
        return new Open(attributeValue, i2, stanzaTypeValueOf);
    }
}
