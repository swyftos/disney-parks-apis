package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers;

import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Stanza;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class AbstractJidTypeFilter implements StanzaFilter {
    protected final JidType jidType;

    protected enum JidType {
        entityFull,
        entityBare,
        domainFull,
        domainBare,
        any
    }

    protected abstract Jid getJidToInspect(Stanza stanza);

    protected AbstractJidTypeFilter(JidType jidType) {
        this.jidType = jidType;
    }
}
