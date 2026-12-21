package org.jivesoftware.smackx.iot.provisioning.provider;

import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.iot.provisioning.element.IoTIsFriendResponse;
import org.jivesoftware.smackx.mam.element.MamElements;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class IoTIsFriendResponseProvider extends IQProvider<IoTIsFriendResponse> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public IoTIsFriendResponse parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws XmppStringprepException {
        return new IoTIsFriendResponse(ParserUtils.getJidAttribute(xmlPullParser).asBareJid(), ParserUtils.getBooleanAttribute(xmlPullParser, MamElements.MamResultExtension.ELEMENT).booleanValue());
    }
}
