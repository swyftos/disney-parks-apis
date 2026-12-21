package org.jivesoftware.smack.packet;

import org.jivesoftware.smack.packet.MessageOrPresence;
import org.jivesoftware.smack.packet.StanzaBuilder;
import org.jivesoftware.smack.packet.id.StanzaIdSource;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class MessageOrPresenceBuilder<MP extends MessageOrPresence<? extends MessageOrPresenceBuilder<MP, SB>>, SB extends StanzaBuilder<SB>> extends StanzaBuilder<SB> {
    @Override // org.jivesoftware.smack.packet.StanzaBuilder
    public abstract MP build();

    protected MessageOrPresenceBuilder(Stanza stanza, StanzaIdSource stanzaIdSource) {
        super(stanza, stanzaIdSource);
    }

    protected MessageOrPresenceBuilder(Stanza stanza, String str) {
        super(stanza, str);
    }

    protected MessageOrPresenceBuilder(StanzaIdSource stanzaIdSource) {
        super(stanzaIdSource);
    }

    protected MessageOrPresenceBuilder(String str) {
        super(str);
    }
}
