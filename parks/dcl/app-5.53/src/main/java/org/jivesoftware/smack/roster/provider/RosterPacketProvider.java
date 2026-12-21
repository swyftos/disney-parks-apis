package org.jivesoftware.smack.roster.provider;

import java.io.IOException;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.roster.packet.RosterPacket;
import org.jivesoftware.smack.roster.packet.RosterVer;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;
import org.jxmpp.jid.impl.JidCreate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RosterPacketProvider extends IQProvider<RosterPacket> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final RosterPacketProvider INSTANCE = new RosterPacketProvider();

    @Override // org.jivesoftware.smack.provider.IQProvider
    public RosterPacket parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException {
        RosterPacket rosterPacket = new RosterPacket();
        rosterPacket.setVersion(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, RosterVer.ELEMENT));
        while (true) {
            int i2 = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            if (i2 == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals("item")) {
                    rosterPacket.addRosterItem(parseItem(xmlPullParser));
                }
            } else if (i2 != 2) {
                continue;
            } else {
                String name2 = xmlPullParser.getName();
                name2.getClass();
                if (name2.equals("query") && xmlPullParser.getDepth() == i) {
                    return rosterPacket;
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.jivesoftware.smack.roster.provider.RosterPacketProvider$1, reason: invalid class name */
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

    public static RosterPacket.Item parseItem(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText;
        ParserUtils.assertAtStartTag(xmlPullParser, "item");
        int depth = xmlPullParser.getDepth();
        RosterPacket.Item item = new RosterPacket.Item(JidCreate.bareFrom(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "jid")), xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "name"));
        item.setSubscriptionPending("subscribe".equals(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "ask")));
        item.setItemType(RosterPacket.ItemType.fromString(xmlPullParser.getAttributeValue(HttpUrl.FRAGMENT_ENCODE_SET, "subscription")));
        item.setApproved(ParserUtils.getBooleanAttribute(xmlPullParser, "approved", false));
        while (true) {
            int i = AnonymousClass1.$SwitchMap$org$jivesoftware$smack$xml$XmlPullParser$Event[xmlPullParser.next().ordinal()];
            if (i == 1) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals(RosterPacket.Item.GROUP) && (strNextText = xmlPullParser.nextText()) != null && strNextText.trim().length() > 0) {
                    item.addGroupName(strNextText);
                }
            } else if (i == 2 && xmlPullParser.getDepth() == depth) {
                ParserUtils.assertAtEndTag(xmlPullParser);
                return item;
            }
        }
    }
}
