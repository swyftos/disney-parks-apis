package org.jivesoftware.smackx.message_markup.provider;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.message_markup.element.BlockQuoteElement;
import org.jivesoftware.smackx.message_markup.element.CodeBlockElement;
import org.jivesoftware.smackx.message_markup.element.ListElement;
import org.jivesoftware.smackx.message_markup.element.MarkupElement;
import org.jivesoftware.smackx.message_markup.element.SpanElement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class MarkupElementProvider extends ExtensionElementProvider<MarkupElement> {
    @Override // org.jivesoftware.smack.provider.Provider
    public MarkupElement parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        MarkupElement.Builder builder = MarkupElement.getBuilder();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int integerAttributeOrThrow = -1;
        int integerAttributeOrThrow2 = -1;
        int integerAttributeOrThrow3 = -1;
        int integerAttributeOrThrow4 = -1;
        while (true) {
            int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            byte b = 2;
            int i3 = 0;
            if (i2 == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                switch (name.hashCode()) {
                    case -1381356710:
                        b = !name.equals(BlockQuoteElement.ELEMENT) ? (byte) -1 : (byte) 0;
                        break;
                    case 3453:
                        b = !name.equals("li") ? (byte) -1 : (byte) 1;
                        break;
                    case 3059181:
                        if (!name.equals("code")) {
                            b = -1;
                        }
                        break;
                    case 3322014:
                        b = !name.equals(ListElement.ELEMENT) ? (byte) -1 : (byte) 3;
                        break;
                    case 3536714:
                        b = !name.equals("span") ? (byte) -1 : (byte) 4;
                        break;
                    case 93564239:
                        b = !name.equals(CodeBlockElement.ELEMENT) ? (byte) -1 : (byte) 5;
                        break;
                    case 1189352828:
                        b = !name.equals(SpanElement.emphasis) ? (byte) -1 : (byte) 6;
                        break;
                    case 1550463001:
                        b = !name.equals(SpanElement.deleted) ? (byte) -1 : (byte) 7;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        builder.setBlockQuote(ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, MarkupElement.MarkupChildElement.ATTR_START, "Message Markup BlockQuoteElement MUST contain a 'start' attribute."), ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, "end", "Message Markup BlockQuoteElement MUST contain a 'end' attribute."));
                        break;
                    case 1:
                        arrayList.add(new ListElement.ListEntryElement(ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, MarkupElement.MarkupChildElement.ATTR_START, "Message Markup ListElement 'li' MUST contain a 'start' attribute.")));
                        break;
                    case 2:
                        hashSet.add(SpanElement.SpanStyle.code);
                        break;
                    case 3:
                        arrayList = new ArrayList();
                        integerAttributeOrThrow3 = ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, MarkupElement.MarkupChildElement.ATTR_START, "Message Markup ListElement MUST contain a 'start' attribute.");
                        integerAttributeOrThrow4 = ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, "end", "Message Markup ListElement MUST contain a 'end' attribute.");
                        break;
                    case 4:
                        hashSet = new HashSet();
                        integerAttributeOrThrow = ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, MarkupElement.MarkupChildElement.ATTR_START, "Message Markup SpanElement MUST contain a 'start' attribute.");
                        integerAttributeOrThrow2 = ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, "end", "Message Markup SpanElement MUST contain a 'end' attribute.");
                        break;
                    case 5:
                        builder.setCodeBlock(ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, MarkupElement.MarkupChildElement.ATTR_START, "Message Markup CodeBlockElement MUST contain a 'start' attribute."), ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, "end", "Message Markup CodeBlockElement MUST contain a 'end' attribute."));
                        break;
                    case 6:
                        hashSet.add(SpanElement.SpanStyle.emphasis);
                        break;
                    case 7:
                        hashSet.add(SpanElement.SpanStyle.deleted);
                        break;
                }
            } else if (i2 == 2) {
                if (xmlPullParser.getDepth() == i) {
                    return builder.build();
                }
                String name2 = xmlPullParser.getName();
                name2.getClass();
                if (name2.equals(ListElement.ELEMENT)) {
                    MarkupElement.Builder.ListBuilder listBuilderBeginList = builder.beginList();
                    if (arrayList.size() > 0 && ((ListElement.ListEntryElement) arrayList.get(0)).getStart() != integerAttributeOrThrow3) {
                        throw new IOException("Error while parsing incoming MessageMarkup ListElement: 'start' attribute of first 'li' element must equal 'start' attribute of list.");
                    }
                    while (i3 < arrayList.size()) {
                        listBuilderBeginList.addEntry(((ListElement.ListEntryElement) arrayList.get(i3)).getStart(), i3 < arrayList.size() - 1 ? ((ListElement.ListEntryElement) arrayList.get(i3 + 1)).getStart() : integerAttributeOrThrow4);
                        i3++;
                    }
                    listBuilderBeginList.endList();
                } else if (name2.equals("span")) {
                    builder.addSpan(integerAttributeOrThrow, integerAttributeOrThrow2, hashSet);
                    integerAttributeOrThrow = -1;
                    integerAttributeOrThrow2 = -1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.jivesoftware.smackx.message_markup.provider.MarkupElementProvider$1, reason: invalid class name */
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
}
