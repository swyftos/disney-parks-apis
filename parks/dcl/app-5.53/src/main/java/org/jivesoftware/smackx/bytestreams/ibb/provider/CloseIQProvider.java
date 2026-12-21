package org.jivesoftware.smackx.bytestreams.ibb.provider;

import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.bytestreams.ibb.packet.Close;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class CloseIQProvider extends IQProvider<Close> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public Close parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) {
        return new Close(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "sid"));
    }
}
