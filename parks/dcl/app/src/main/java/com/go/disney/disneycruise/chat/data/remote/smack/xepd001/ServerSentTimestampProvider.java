package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import java.io.IOException;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.parsing.SmackParsingException;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.util.PacketParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smack.xml.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public class ServerSentTimestampProvider extends ExtensionElementProvider<ServerSentTimestampExtension> {
    @Override // org.jivesoftware.smack.provider.Provider
    public ServerSentTimestampExtension parse(XmlPullParser parser, int initialDepth, XmlEnvironment xmlEnvironment) throws XmlPullParserException, IOException, SmackParsingException {
        return new ServerSentTimestampExtension(PacketParserUtils.parseElementText(parser));
    }
}
