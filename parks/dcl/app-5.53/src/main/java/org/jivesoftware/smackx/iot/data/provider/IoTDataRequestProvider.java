package org.jivesoftware.smackx.iot.data.provider;

import java.io.IOException;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.IQProvider;
import org.jivesoftware.smack.util.ParserUtils;
import org.jivesoftware.smack.xml.XmlPullParser;
import org.jivesoftware.smackx.iot.data.element.IoTDataRequest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class IoTDataRequestProvider extends IQProvider<IoTDataRequest> {
    @Override // org.jivesoftware.smack.provider.IQProvider
    public IoTDataRequest parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) throws IOException {
        return new IoTDataRequest(ParserUtils.getIntegerAttributeOrThrow(xmlPullParser, "seqnr", "IoT data request without sequence number"), ParserUtils.getBooleanAttribute(xmlPullParser, "momentary", false));
    }
}
