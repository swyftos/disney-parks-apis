package org.jivesoftware.smackx.stanza_content_encryption.element;

import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class FromAffixElement extends JidAffixElement {
    public static final String ELEMENT = "from";

    public FromAffixElement(Jid jid) {
        super(jid);
    }

    @Override // org.jivesoftware.smack.packet.NamedElement
    public String getElementName() {
        return "from";
    }
}
