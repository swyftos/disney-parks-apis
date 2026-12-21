package org.jivesoftware.smackx.xdatalayout.provider;

import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.xdatalayout.packet.DataLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class DataLayoutProvider {
    public static DataLayout parse(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        DataLayout dataLayout = new DataLayout(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, AnnotatedPrivateKey.LABEL));
        parseLayout(dataLayout.getPageLayout(), xmlPullParser);
        return dataLayout;
    }

    private static DataLayout.Section parseSection(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        DataLayout.Section section = new DataLayout.Section(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, AnnotatedPrivateKey.LABEL));
        parseLayout(section.getSectionLayout(), xmlPullParser);
        return section;
    }

    private static void parseLayout(List<DataLayout.DataFormLayoutElement> list, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            if (i == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                switch (name) {
                    case "fieldref":
                        list.add(parseFieldref(xmlPullParser));
                        break;
                    case "reportedref":
                        list.add(new DataLayout.Reportedref());
                        break;
                    case "text":
                        list.add(new DataLayout.Text(xmlPullParser.nextText()));
                        break;
                    case "section":
                        list.add(parseSection(xmlPullParser));
                        break;
                }
            } else if (i == 2 && xmlPullParser.getDepth() == depth) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: org.jivesoftware.smackx.xdatalayout.provider.DataLayoutProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event;

        static {
            int[] iArr = new int[XmlPullParser.Event.values().length];
            $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event = iArr;
            try {
                iArr[XmlPullParser.Event.START_ELEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[XmlPullParser.Event.END_ELEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static DataLayout.Fieldref parseFieldref(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        DataLayout.Fieldref fieldref = new DataLayout.Fieldref(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "var"));
        while (true) {
            if (xmlPullParser.next() == XmlPullParser.Event.END_ELEMENT && xmlPullParser.getDepth() == depth) {
                return fieldref;
            }
        }
    }
}
