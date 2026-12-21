package org.jivesoftware.smackx.ox.provider;

import java.io.IOException;
import java.util.Date;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.ox.element.PubkeyElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class PubkeyElementProvider extends ExtensionElementProvider<PubkeyElement> {
    public static final PubkeyElementProvider INSTANCE = new PubkeyElementProvider();

    @Override // org.jivesoftware.smack.provider.Provider
    public PubkeyElement parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws SmackParsingException.SmackTextParseException, XmlPullParserException, IOException {
        Date dateFromOptionalXep82String = ParserUtils.getDateFromOptionalXep82String(xmlPullParser.getAttributeValue(null, "date"));
        while (true) {
            if (xmlPullParser.next() == XmlPullParser.Event.START_ELEMENT) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals("data")) {
                    return new PubkeyElement(new PubkeyElement.PubkeyDataElement(xmlPullParser.nextText()), dateFromOptionalXep82String);
                }
            }
        }
    }
}
