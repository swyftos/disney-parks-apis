package org.jivesoftware.smackx.workgroup.agent;

import org.jivesoftware.smack.packet.Presence;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public interface AgentRosterListener {
    void agentAdded(EntityBareJid entityBareJid);

    void agentRemoved(EntityBareJid entityBareJid);

    void presenceChanged(Presence presence);
}
