package org.jivesoftware.smackx.jid_prep.element;

import org.jivesoftware.smack.packet.IQ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class JidPrepIq extends IQ {
    public static final String ELEMENT = "jid";
    public static final String NAMESPACE = "urn:xmpp:jidprep:0";
    private final String jid;

    public JidPrepIq(String str) {
        super("jid", "urn:xmpp:jidprep:0");
        this.jid = str;
    }

    public String getJid() {
        return this.jid;
    }

    @Override // org.jivesoftware.smack.packet.IQ
    protected IQ.IQChildElementXmlStringBuilder getIQChildElementBuilder(IQ.IQChildElementXmlStringBuilder iQChildElementXmlStringBuilder) {
        iQChildElementXmlStringBuilder.rightAngleBracket();
        iQChildElementXmlStringBuilder.escape(this.jid);
        return iQChildElementXmlStringBuilder;
    }
}
