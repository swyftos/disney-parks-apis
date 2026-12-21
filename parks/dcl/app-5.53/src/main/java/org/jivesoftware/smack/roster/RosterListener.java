package org.jivesoftware.smack.roster;

import java.util.Collection;
import org.jivesoftware.smack.packet.Presence;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface RosterListener {
    void entriesAdded(Collection<Jid> collection);

    void entriesDeleted(Collection<Jid> collection);

    void entriesUpdated(Collection<Jid> collection);

    void presenceChanged(Presence presence);
}
