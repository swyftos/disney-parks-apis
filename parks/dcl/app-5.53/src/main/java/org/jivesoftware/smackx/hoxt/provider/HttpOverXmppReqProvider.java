package org.jivesoftware.smackx.hoxt.provider;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.hoxt.packet.AbstractHttpOverXmpp;
import org.jivesoftware.smackx.hoxt.packet.HttpMethod;
import org.jivesoftware.smackx.hoxt.packet.HttpOverXmppReq;
import org.jivesoftware.smackx.jingle.element.Jingle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class HttpOverXmppReqProvider extends AbstractHttpOverXmppProvider<HttpOverXmppReq> {
    private static final String ATTRIBUTE_MAX_CHUNK_SIZE = "maxChunkSize";
    private static final String ATTRIBUTE_METHOD = "method";
    private static final String ATTRIBUTE_RESOURCE = "resource";

    @Override // org.jivesoftware.smack.provider.IQProvider
    public HttpOverXmppReq parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        HttpOverXmppReq.Builder builder = HttpOverXmppReq.builder();
        builder.setResource(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, ATTRIBUTE_RESOURCE));
        builder.setVersion(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "version"));
        builder.setMethod(HttpMethod.valueOf(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, ATTRIBUTE_METHOD)));
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "sipub");
        String attributeValue2 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, AbstractHttpOverXmpp.Ibb.ELEMENT);
        String attributeValue3 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, Jingle.ELEMENT);
        if (attributeValue != null) {
            builder.setSipub(ParserUtils.parseXmlBoolean(attributeValue));
        }
        if (attributeValue2 != null) {
            builder.setIbb(ParserUtils.parseXmlBoolean(attributeValue2));
        }
        if (attributeValue3 != null) {
            builder.setJingle(ParserUtils.parseXmlBoolean(attributeValue3));
        }
        String attributeValue4 = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, ATTRIBUTE_MAX_CHUNK_SIZE);
        if (attributeValue4 != null) {
            builder.setMaxChunkSize(Integer.parseInt(attributeValue4));
        }
        builder.setHeaders(parseHeaders(xmlPullParser));
        builder.setData(parseData(xmlPullParser));
        return builder.build();
    }
}
