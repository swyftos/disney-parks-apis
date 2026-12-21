package org.jivesoftware.smackx.httpfileupload.element;

import java.net.URL;
import org.jivesoftware.smack.packet.IQ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Slot_V0_2 extends Slot {
    public static final String NAMESPACE = "urn:xmpp:http:upload";

    public Slot_V0_2(URL url, URL url2) {
        super(url, url2, null, "urn:xmpp:http:upload");
    }

    @Override // org.jivesoftware.smackx.httpfileupload.element.Slot, org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.rightAngleBracket();
        iQChildElementXmlStringBuilder.element("put", this.putUrl.toString());
        iQChildElementXmlStringBuilder.element("get", this.getUrl.toString());
        return iQChildElementXmlStringBuilder;
    }
}
