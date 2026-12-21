package org.jivesoftware.smackx.sid.provider;

import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.sid.element.StanzaIdElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class StanzaIdProvider extends ExtensionElementProvider<StanzaIdElement> {
    public static final StanzaIdProvider INSTANCE = new StanzaIdProvider();

    @Override // org.jivesoftware.smack.provider.Provider
    public StanzaIdElement parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) {
        return new StanzaIdElement(xmlPullParser.getAttributeValue(null, "id"), xmlPullParser.getAttributeValue(null, StanzaIdElement.ATTR_BY));
    }
}
