package org.jivesoftware.smackx.eme.provider;

import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.eme.element.ExplicitMessageEncryptionElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ExplicitMessageEncryptionProvider extends ExtensionElementProvider<ExplicitMessageEncryptionElement> {
    @Override // org.jivesoftware.smack.provider.Provider
    public ExplicitMessageEncryptionElement parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) {
        return new ExplicitMessageEncryptionElement(xmlPullParser.getAttributeValue(null, "namespace"), xmlPullParser.getAttributeValue(null, "name"));
    }
}
