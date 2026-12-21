package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import java.io.IOException;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.PacketParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ServerReceivedTimestampProvider extends ExtensionElementProvider<ServerReceivedTimestampExtension> {
    /* JADX INFO: renamed from: parse, reason: merged with bridge method [inline-methods] */
    public ServerReceivedTimestampExtension m614parse(XmlPullParser parser, int initialDepth, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        return new ServerReceivedTimestampExtension(PacketParserUtils.parseElementText(parser));
    }
}
