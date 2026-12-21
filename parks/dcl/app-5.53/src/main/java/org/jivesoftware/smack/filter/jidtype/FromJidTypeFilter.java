package org.jivesoftware.smack.filter.jidtype;

import org.jivesoftware.smack.packet.Stanza;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class FromJidTypeFilter extends AbstractJidTypeFilter {
    public static final FromJidTypeFilter ENTITY_BARE_JID = new FromJidTypeFilter(AbstractJidTypeFilter.JidType.EntityBareJid);

    public FromJidTypeFilter(AbstractJidTypeFilter.JidType jidType) {
        super(jidType);
    }

    @Override // org.jivesoftware.smack.filter.jidtype.AbstractJidTypeFilter
    protected Jid getJidToMatchFrom(Stanza stanza) {
        return stanza.getFrom();
    }
}
