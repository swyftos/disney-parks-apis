package org.jivesoftware.smackx.sid.provider;

import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.sid.element.OriginIdElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class OriginIdProvider extends ExtensionElementProvider<OriginIdElement> {
    public static final OriginIdProvider INSTANCE;

    @Deprecated
    public static final OriginIdProvider TEST_INSTANCE;

    static {
        OriginIdProvider originIdProvider = new OriginIdProvider();
        INSTANCE = originIdProvider;
        TEST_INSTANCE = originIdProvider;
    }

    @Override // org.jivesoftware.smack.provider.Provider
    public OriginIdElement parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) {
        return new OriginIdElement(xmlPullParser.getAttributeValue(null, "id"));
    }
}
