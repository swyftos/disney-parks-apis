package org.jivesoftware.smackx.workgroup.agent;

import org.jivesoftware.smack.packet.Presence;
import org.jxmpp.jid.EntityBareJid;

/* JADX INFO: loaded from: classes7.dex */
public interface AgentRosterListener {
    void agentAdded(EntityBareJid entityBareJid);

    void agentRemoved(EntityBareJid entityBareJid);

    void presenceChanged(Presence presence);
}
