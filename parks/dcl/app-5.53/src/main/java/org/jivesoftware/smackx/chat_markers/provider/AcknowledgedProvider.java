package org.jivesoftware.smackx.chat_markers.provider;

import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.chat_markers.element.ChatMarkersElements;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class AcknowledgedProvider extends ExtensionElementProvider<ChatMarkersElements.AcknowledgedExtension> {
    @Override // org.jivesoftware.smack.provider.Provider
    public ChatMarkersElements.AcknowledgedExtension parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) {
        return new ChatMarkersElements.AcknowledgedExtension(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "id"));
    }
}
