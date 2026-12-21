package org.jivesoftware.smackx.jingle.transports.jingle_s5b.provider;

import java.io.IOException;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jivesoftware.smackx.bytestreams.socks5.packet.Bytestream;
import org.jivesoftware.smackx.jingle.provider.JingleContentTransportProvider;
import org.jivesoftware.smackx.jingle.transports.jingle_s5b.elements.JingleS5BTransport;
import org.jivesoftware.smackx.jingle.transports.jingle_s5b.elements.JingleS5BTransportCandidate;
import org.jivesoftware.smackx.jingle.transports.jingle_s5b.elements.JingleS5BTransportInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JingleS5BTransportProvider extends JingleContentTransportProvider<JingleS5BTransport> {
    @Override // org.jivesoftware.smackx.jingle.provider.JingleContentTransportProvider, org.jivesoftware.smack.provider.Provider
    public JingleS5BTransport parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        JingleS5BTransport.Builder builder = JingleS5BTransport.getBuilder();
        builder.setStreamId(xmlPullParser.getAttributeValue(null, "sid"));
        builder.setDestinationAddress(xmlPullParser.getAttributeValue(null, JingleS5BTransport.ATTR_DSTADDR));
        String attributeValue = xmlPullParser.getAttributeValue(null, JingleS5BTransport.ATTR_MODE);
        if (attributeValue != null) {
            Bytestream.Mode mode = Bytestream.Mode.udp;
            if (!attributeValue.equals(mode.toString())) {
                mode = Bytestream.Mode.tcp;
            }
            builder.setMode(mode);
        }
        while (true) {
            int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$TagEvent[xmlPullParser.nextTag().ordinal()];
            if (i2 == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                switch (name) {
                    case "candidate-error":
                        builder.setTransportInfo(JingleS5BTransportInfo.CandidateError.INSTANCE);
                        break;
                    case "activated":
                        builder.setTransportInfo(new JingleS5BTransportInfo.CandidateActivated(xmlPullParser.getAttributeValue(null, "cid")));
                        break;
                    case "candidate":
                        JingleS5BTransportCandidate.Builder builder2 = JingleS5BTransportCandidate.getBuilder();
                        builder2.setCandidateId(xmlPullParser.getAttributeValue(null, "cid"));
                        builder2.setHost(ParserUtils.getInternetAddressIngoringZoneIdAttribute(xmlPullParser, JingleS5BTransportCandidate.ATTR_HOST));
                        builder2.setJid(xmlPullParser.getAttributeValue(null, "jid"));
                        builder2.setPriority(Integer.parseInt(xmlPullParser.getAttributeValue(null, JingleS5BTransportCandidate.ATTR_PRIORITY)));
                        String attributeValue2 = xmlPullParser.getAttributeValue(null, JingleS5BTransportCandidate.ATTR_PORT);
                        if (attributeValue2 != null) {
                            builder2.setPort(Integer.parseInt(attributeValue2));
                        }
                        String attributeValue3 = xmlPullParser.getAttributeValue(null, "type");
                        if (attributeValue3 != null) {
                            builder2.setType(JingleS5BTransportCandidate.Type.fromString(attributeValue3));
                        }
                        builder.addTransportCandidate(builder2.build());
                        break;
                    case "proxy-error":
                        builder.setTransportInfo(JingleS5BTransportInfo.ProxyError.INSTANCE);
                        break;
                    case "candidate-used":
                        builder.setTransportInfo(new JingleS5BTransportInfo.CandidateUsed(xmlPullParser.getAttributeValue(null, "cid")));
                        break;
                }
            } else if (i2 == 2 && xmlPullParser.getDepth() == i) {
                return builder.build();
            }
        }
    }

    /* JADX INFO: renamed from: org.jivesoftware.smackx.jingle.transports.jingle_s5b.provider.JingleS5BTransportProvider$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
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
        }
    }
}
