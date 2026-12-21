package org.jivesoftware.smackx.jingle_filetransfer.provider;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.hashes.element.HashElement;
import org.jivesoftware.smackx.hashes.provider.HashElementProvider;
import org.jivesoftware.smackx.jingle.element.JingleContentDescription;
import org.jivesoftware.smackx.jingle.provider.JingleContentDescriptionProvider;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransfer;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;
import org.jxmpp.util.XmppDateTime;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JingleFileTransferProvider extends JingleContentDescriptionProvider<JingleFileTransfer> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.jivesoftware.smackx.jingle.provider.JingleContentDescriptionProvider, org.jivesoftware.smack.provider.Provider
    public JingleFileTransfer parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        ArrayList arrayList = new ArrayList();
        JingleFileTransferChild.Builder builder = JingleFileTransferChild.getBuilder();
        while (true) {
            int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[xmlPullParser.nextTag().ordinal()];
            if (i2 == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                switch (name) {
                    case "date":
                        try {
                            builder.setDate(XmppDateTime.parseXEP0082Date(xmlPullParser.nextText()));
                            break;
                        } catch (ParseException e) {
                            throw new SmackParsingException.SmackTextParseException(e);
                        }
                        break;
                    case "desc":
                        builder.setDescription(xmlPullParser.nextText());
                        break;
                    case "hash":
                        builder.setHash((HashElement) HashElementProvider.INSTANCE.parse(xmlPullParser));
                        break;
                    case "name":
                        builder.setName(xmlPullParser.nextText());
                        break;
                    case "size":
                        builder.setSize(Integer.parseInt(xmlPullParser.nextText()));
                        break;
                    case "range":
                        builder.setRange(parseRangeElement(xmlPullParser));
                        break;
                    case "media-type":
                        builder.setMediaType(xmlPullParser.nextText());
                        break;
                }
            } else if (i2 != 2) {
                continue;
            } else {
                String name2 = xmlPullParser.getName();
                name2.getClass();
                if (name2.equals(JingleContentDescription.ELEMENT)) {
                    return new JingleFileTransfer(arrayList);
                }
                if (name2.equals(JingleFileTransferChild.ELEMENT)) {
                    arrayList.add(builder.build());
                    builder = JingleFileTransferChild.getBuilder();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Range parseRangeElement(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, SmackParsingException {
        int depth = xmlPullParser.getDepth();
        Integer integerAttribute = ParserUtils.getIntegerAttribute(xmlPullParser, Range.ATTR_OFFSET);
        Integer integerAttribute2 = ParserUtils.getIntegerAttribute(xmlPullParser, Range.ATTR_LENGTH);
        HashElement hashElement = null;
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            if (i == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals(HashElement.ELEMENT)) {
                    hashElement = (HashElement) HashElementProvider.INSTANCE.parse(xmlPullParser);
                }
            } else if (i == 2 && xmlPullParser.getName().equals("range") && xmlPullParser.getDepth() == depth) {
                return new Range(integerAttribute, integerAttribute2, hashElement);
            }
        }
    }

    /* JADX INFO: renamed from: org.jivesoftware.smackx.jingle_filetransfer.provider.JingleFileTransferProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event;
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent;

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
            int[] iArr2 = new int[XmlPullParser.TagEvent.values().length];
            $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent = iArr2;
            try {
                iArr2[XmlPullParser.TagEvent.START_ELEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[XmlPullParser.TagEvent.END_ELEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
