package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import java.io.IOException;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.PacketParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public class ServerReceivedTimestampProvider extends ExtensionElementProvider<ServerReceivedTimestampExtension> {
    @Override // org.jivesoftware.smack.provider.Provider
    public ServerReceivedTimestampExtension parse(XmlPullParser parser, int initialDepth, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        return new ServerReceivedTimestampExtension(PacketParserUtils.parseElementText(parser));
    }
}
