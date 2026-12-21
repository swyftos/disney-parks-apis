package org.jivesoftware.smackx.bob.provider;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.Pair;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.bob.BoBData;
import org.jivesoftware.smackx.bob.ContentId;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class BoBProviderUtil {
    public static Pair<ContentId, BoBData> parseContentIdAndBobData(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        ContentId contentIdFromCid = ContentId.fromCid(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "cid"));
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "type");
        return Pair.create(contentIdFromCid, attributeValue != null ? new BoBData(attributeValue, xmlPullParser.nextText(), ParserUtils.getIntegerAttribute(xmlPullParser, "max-age")) : null);
    }
}
