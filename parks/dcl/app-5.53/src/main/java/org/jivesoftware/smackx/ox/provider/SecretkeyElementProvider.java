package org.jivesoftware.smackx.ox.provider;

import java.io.IOException;
import java.nio.charset.Charset;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.ox.element.SecretkeyElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class SecretkeyElementProvider extends ExtensionElementProvider<SecretkeyElement> {
    public static final SecretkeyElementProvider TEST_INSTANCE = new SecretkeyElementProvider();

    @Override // org.jivesoftware.smack.provider.Provider
    public SecretkeyElement parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        return new SecretkeyElement(xmlPullParser.nextText().getBytes(Charset.forName("UTF-8")));
    }
}
