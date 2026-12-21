package org.jivesoftware.smack.xml.xpp3;

import java.io.Reader;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jivesoftware.smack.xml.XmlPullParserFactory;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Xpp3XmlPullParserFactory implements XmlPullParserFactory {
    public static final String FEATURE_XML_ROUNDTRIP = "http://xmlpull.org/v1/doc/features.html#xml-roundtrip";
    private static final Logger LOGGER = Logger.getLogger(Xpp3XmlPullParserFactory.class.getName());
    public static final boolean XML_PULL_PARSER_SUPPORTS_ROUNDTRIP;
    private static final org.xmlpull.v1.XmlPullParserFactory XPP3_XML_PULL_PARSER_FACTORY;

    static {
        boolean z;
        try {
            org.xmlpull.v1.XmlPullParserFactory xmlPullParserFactoryNewInstance = org.xmlpull.v1.XmlPullParserFactory.newInstance();
            XPP3_XML_PULL_PARSER_FACTORY = xmlPullParserFactoryNewInstance;
            try {
                z = true;
                xmlPullParserFactoryNewInstance.newPullParser().setFeature(FEATURE_XML_ROUNDTRIP, true);
            } catch (XmlPullParserException e) {
                LOGGER.log(Level.FINEST, "XmlPullParser does not support XML_ROUNDTRIP", (Throwable) e);
                z = false;
            }
            XML_PULL_PARSER_SUPPORTS_ROUNDTRIP = z;
        } catch (XmlPullParserException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // org.jivesoftware.smack.xml.XmlPullParserFactory
    public Xpp3XmlPullParser newXmlPullParser(Reader reader) throws org.jivesoftware.smack.xml.XmlPullParserException {
        try {
            XmlPullParser xmlPullParserNewPullParser = XPP3_XML_PULL_PARSER_FACTORY.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            xmlPullParserNewPullParser.setInput(reader);
            if (XML_PULL_PARSER_SUPPORTS_ROUNDTRIP) {
                try {
                    xmlPullParserNewPullParser.setFeature(FEATURE_XML_ROUNDTRIP, true);
                } catch (XmlPullParserException e) {
                    LOGGER.log(Level.SEVERE, "XmlPullParser does not support XML_ROUNDTRIP, although it was first determined to be supported", (Throwable) e);
                }
            }
            return new Xpp3XmlPullParser(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e2) {
            throw new org.jivesoftware.smack.xml.XmlPullParserException(e2);
        }
    }
}
