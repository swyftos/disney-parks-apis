package com.go.disney.disneycruise.chat.data.remote.smack.chat_markers;

import org.jivesoftware.smack.packet.Stanza;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PossibleFromTypeFilter extends AbstractPossibleJidTypeFilter {
    public static final PossibleFromTypeFilter ENTITY_FULL_JID = new PossibleFromTypeFilter(AbstractJidTypeFilter.JidType.entityFull);
    public static final PossibleFromTypeFilter ENTITY_BARE_JID = new PossibleFromTypeFilter(AbstractJidTypeFilter.JidType.entityBare);
    public static final PossibleFromTypeFilter DOMAIN_FULL_JID = new PossibleFromTypeFilter(AbstractJidTypeFilter.JidType.domainFull);
    public static final PossibleFromTypeFilter DOMAIN_BARE_JID = new PossibleFromTypeFilter(AbstractJidTypeFilter.JidType.domainBare);
    public static final PossibleFromTypeFilter FROM_ANY_JID = new PossibleFromTypeFilter(AbstractJidTypeFilter.JidType.any);

    private PossibleFromTypeFilter(AbstractJidTypeFilter.JidType jidType) {
        super(jidType);
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.AbstractJidTypeFilter
    protected Jid getJidToInspect(Stanza stanza) {
        return stanza.getFrom();
    }
}
