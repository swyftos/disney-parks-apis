package org.jivesoftware.smackx.hoxt.provider;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.hoxt.packet.HttpOverXmppResp;
import org.jivesoftware.smackx.shim.packet.HeadersExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class HttpOverXmppRespProvider extends AbstractHttpOverXmppProvider<HttpOverXmppResp> {
    private static final String ATTRIBUTE_STATUS_CODE = "statusCode";
    private static final String ATTRIBUTE_STATUS_MESSAGE = "statusMessage";

    @Override // org.jivesoftware.smack.provider.IQProvider
    public HttpOverXmppResp parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "version");
        String attributeValue2 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, ATTRIBUTE_STATUS_MESSAGE);
        int i2 = Integer.parseInt(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, ATTRIBUTE_STATUS_CODE));
        HeadersExtension headers = parseHeaders(xmlPullParser);
        return HttpOverXmppResp.builder().setHeaders(headers).setData(parseData(xmlPullParser)).setStatusCode(i2).setStatusMessage(attributeValue2).setVersion(attributeValue).build();
    }
}
