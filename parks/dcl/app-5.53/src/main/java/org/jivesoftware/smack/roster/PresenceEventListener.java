package org.jivesoftware.smack.roster;

import org.jivesoftware.smack.packet.Presence;
import org.jxmpp.jid.BareJid;
import org.jxmpp.jid.FullJid;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface PresenceEventListener {
    void presenceAvailable(FullJid fullJid, Presence presence);

    void presenceError(Jid jid, Presence presence);

    void presenceSubscribed(BareJid bareJid, Presence presence);

    void presenceUnavailable(FullJid fullJid, Presence presence);

    void presenceUnsubscribed(BareJid bareJid, Presence presence);
}
