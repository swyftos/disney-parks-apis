package org.jivesoftware.smackx.jingle.provider;

import java.io.IOException;
import java.util.logging.Logger;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.ExtensionElement;
import org.jivesoftware.smack.packet.IqData;
import org.jivesoftware.smack.packet.StandardExtensionElement;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.parsing.StandardExtensionElementProvider;
import org.jivesoftware.smack.provider.AbstractC0065IqProvider;
import org.jivesoftware.smack.util.PacketParserUtils;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.jingle.element.Jingle;
import org.jivesoftware.smackx.jingle.element.JingleAction;
import org.jivesoftware.smackx.jingle.element.JingleContent;
import org.jivesoftware.smackx.jingle.element.JingleContentDescription;
import org.jivesoftware.smackx.jingle.element.JingleContentTransport;
import org.jivesoftware.smackx.jingle.element.JingleReason;
import org.jivesoftware.smackx.jingle.element.UnknownJingleContentDescription;
import org.jivesoftware.smackx.jingle.element.UnknownJingleContentTransport;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JingleProvider extends AbstractC0065IqProvider<Jingle> {
    private static final Logger LOGGER = Logger.getLogger(JingleProvider.class.getName());

    @Override // org.jivesoftware.smack.provider.AbstractC0065IqProvider
    public Jingle parse(XmlPullParser xmlPullParser, int i, IqData iqData, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        Jingle.Builder builder = Jingle.builder(iqData);
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "action");
        if (attributeValue != null) {
            builder.setAction(JingleAction.fromString(attributeValue));
        }
        builder.setInitiator(ParserUtils.getFullJidAttribute(xmlPullParser, Jingle.INITIATOR_ATTRIBUTE_NAME));
        builder.setResponder(ParserUtils.getFullJidAttribute(xmlPullParser, Jingle.RESPONDER_ATTRIBUTE_NAME));
        builder.setSessionId(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "sid"));
        while (true) {
            int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            if (i2 == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals(JingleReason.ELEMENT)) {
                    builder.setReason(parseJingleReason(xmlPullParser));
                } else if (name.equals("content")) {
                    builder.addJingleContent(parseJingleContent(xmlPullParser, xmlPullParser.getDepth()));
                } else {
                    LOGGER.severe("Unknown Jingle element: " + name);
                }
            } else if (i2 == 2 && xmlPullParser.getDepth() == i) {
                return builder.build();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JingleContent parseJingleContent(XmlPullParser xmlPullParser, int i) throws XmlPullParserException, IOException, SmackParsingException {
        JingleContentTransport unknownJingleContentTransport;
        JingleContentDescription unknownJingleContentDescription;
        JingleContent.Builder builder = JingleContent.getBuilder();
        builder.setCreator(JingleContent.Creator.valueOf(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "creator")));
        builder.setDisposition(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, JingleContent.DISPOSITION_ATTRIBUTE_NAME));
        builder.setName(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "name"));
        String attributeValue = xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, JingleContent.SENDERS_ATTRIBUTE_NAME);
        if (attributeValue != null) {
            builder.setSenders(JingleContent.Senders.valueOf(attributeValue));
        }
        while (true) {
            int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            if (i2 == 1) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                name.getClass();
                if (name.equals(JingleContentDescription.ELEMENT)) {
                    JingleContentDescriptionProvider<?> jingleContentDescriptionProvider = JingleContentProviderManager.getJingleContentDescriptionProvider(namespace);
                    if (jingleContentDescriptionProvider == null) {
                        unknownJingleContentDescription = new UnknownJingleContentDescription((StandardExtensionElement) StandardExtensionElementProvider.INSTANCE.parse(xmlPullParser));
                    } else {
                        unknownJingleContentDescription = (JingleContentDescription) jingleContentDescriptionProvider.parse(xmlPullParser);
                    }
                    builder.setDescription(unknownJingleContentDescription);
                } else if (name.equals(JingleContentTransport.ELEMENT)) {
                    JingleContentTransportProvider<?> jingleContentTransportProvider = JingleContentProviderManager.getJingleContentTransportProvider(namespace);
                    if (jingleContentTransportProvider == null) {
                        unknownJingleContentTransport = new UnknownJingleContentTransport((StandardExtensionElement) StandardExtensionElementProvider.INSTANCE.parse(xmlPullParser));
                    } else {
                        unknownJingleContentTransport = (JingleContentTransport) jingleContentTransportProvider.parse(xmlPullParser);
                    }
                    builder.setTransport(unknownJingleContentTransport);
                } else {
                    LOGGER.severe("Unknown Jingle content element: " + name);
                }
            } else if (i2 == 2 && xmlPullParser.getDepth() == i) {
                return builder.build();
            }
        }
    }

    public static JingleReason parseJingleReason(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, SmackParsingException {
        ParserUtils.assertAtStartTag(xmlPullParser);
        int depth = xmlPullParser.getDepth();
        String namespace = xmlPullParser.getNamespace();
        String strNextText = null;
        JingleReason.Reason reasonFromString = null;
        String strNextText2 = null;
        ExtensionElement extensionElement = null;
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[xmlPullParser.nextTag().ordinal()];
            if (i == 1) {
                String name = xmlPullParser.getName();
                String namespace2 = xmlPullParser.getNamespace();
                if (namespace2.equals(namespace)) {
                    name.getClass();
                    if (name.equals("text")) {
                        strNextText2 = xmlPullParser.nextText();
                    } else if (name.equals("alternative-session")) {
                        xmlPullParser.next();
                        strNextText = xmlPullParser.nextText();
                    } else {
                        reasonFromString = JingleReason.Reason.fromString(name);
                    }
                } else {
                    extensionElement = PacketParserUtils.parseExtensionElement(name, namespace2, xmlPullParser, null);
                }
            } else if (i == 2 && xmlPullParser.getDepth() == depth) {
                break;
            }
        }
        if (strNextText != null) {
            return new JingleReason.AlternativeSession(strNextText, strNextText2, extensionElement);
        }
        return new JingleReason(reasonFromString, strNextText2, extensionElement);
    }

    /* JADX INFO: renamed from: org.jivesoftware.smackx.jingle.provider.JingleProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event;
        static final /* synthetic */ int[] $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent;

        static {
            int[] iArr = new int[XmlPullParser.TagEvent.values().length];
            $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent = iArr;
            try {
                iArr[XmlPullParser.TagEvent.START_ELEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[XmlPullParser.TagEvent.END_ELEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[XmlPullParser.Event.values().length];
            $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event = iArr2;
            try {
                iArr2[XmlPullParser.Event.START_ELEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[XmlPullParser.Event.END_ELEMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
