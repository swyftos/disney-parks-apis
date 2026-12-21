package org.jivesoftware.smackx.workgroup.agent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.filter.StanzaTypeFilter;
import org.jivesoftware.smack.packet.Presence;
import org.jivesoftware.smack.packet.PresenceBuilder;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.packet.StanzaBuilder;
import org.jivesoftware.smackx.workgroup.packet.AgentStatus;
import org.jivesoftware.smackx.workgroup.packet.AgentStatusRequest;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.EntityFullJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;
import org.jxmpp.jid.parts.Resourcepart;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class AgentRoster {
    private static final int EVENT_AGENT_ADDED = 0;
    private static final int EVENT_AGENT_REMOVED = 1;
    private static final int EVENT_PRESENCE_CHANGED = 2;
    private static final Logger LOGGER = Logger.getLogger(AgentRoster.class.getName());
    private final XMPPConnection connection;
    private final List<EntityBareJid> entries = new ArrayList();
    private final List<AgentRosterListener> listeners = new ArrayList();
    private final Map<Jid, Map<Resourcepart, Presence>> presenceMap = new HashMap();
    boolean rosterInitialized = false;
    private final EntityBareJid workgroupJID;

    AgentRoster(XMPPConnection xMPPConnection, EntityBareJid entityBareJid) throws SmackException.NotConnectedException, InterruptedException {
        this.connection = xMPPConnection;
        this.workgroupJID = entityBareJid;
        xMPPConnection.addAsyncStanzaListener(new AgentStatusListener(), new StanzaTypeFilter(AgentStatusRequest.class));
        xMPPConnection.addAsyncStanzaListener(new PresencePacketListener(), new StanzaTypeFilter(Presence.class));
        AgentStatusRequest agentStatusRequest = new AgentStatusRequest();
        agentStatusRequest.setTo(entityBareJid);
        xMPPConnection.sendStanza(agentStatusRequest);
    }

    public void reload() throws SmackException.NotConnectedException, InterruptedException {
        AgentStatusRequest agentStatusRequest = new AgentStatusRequest();
        agentStatusRequest.setTo(this.workgroupJID);
        this.connection.sendStanza(agentStatusRequest);
    }

    public void addListener(AgentRosterListener agentRosterListener) {
        synchronized (this.listeners) {
            try {
                if (!this.listeners.contains(agentRosterListener)) {
                    this.listeners.add(agentRosterListener);
                    for (EntityBareJid entityBareJid : getAgents()) {
                        if (this.entries.contains(entityBareJid)) {
                            agentRosterListener.agentAdded(entityBareJid);
                            try {
                                Map<Resourcepart, Presence> map = this.presenceMap.get(JidCreate.from(entityBareJid));
                                if (map != null) {
                                    Iterator<Presence> it = map.values().iterator();
                                    while (it.hasNext()) {
                                        agentRosterListener.presenceChanged(it.next());
                                    }
                                }
                            } catch (XmppStringprepException e) {
                                throw new IllegalStateException(e);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeListener(AgentRosterListener agentRosterListener) {
        synchronized (this.listeners) {
            this.listeners.remove(agentRosterListener);
        }
    }

    public int getAgentCount() {
        return this.entries.size();
    }

    public Set<EntityBareJid> getAgents() {
        HashSet hashSet = new HashSet();
        synchronized (this.entries) {
            try {
                Iterator<EntityBareJid> it = this.entries.iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public boolean contains(Jid jid) {
        if (jid == null) {
            return false;
        }
        synchronized (this.entries) {
            try {
                Iterator<EntityBareJid> it = this.entries.iterator();
                while (it.hasNext()) {
                    if (it.next().equals((CharSequence) jid)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Presence getPresence(Jid jid) {
        Map<Resourcepart, Presence> map = this.presenceMap.get(getPresenceMapKey(jid));
        if (map == null) {
            return ((PresenceBuilder) StanzaBuilder.buildPresence().ofType(Presence.Type.unavailable).from(jid)).build();
        }
        Iterator<Resourcepart> it = map.keySet().iterator();
        Presence presence = null;
        while (it.hasNext()) {
            Presence presence2 = map.get(it.next());
            if (presence == null || presence2.getPriority() > presence.getPriority()) {
                presence = presence2;
            }
        }
        return presence == null ? synthesizeUnvailablePresence(jid) : presence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Jid getPresenceMapKey(Jid jid) {
        return !contains(jid) ? jid.asEntityBareJidIfPossible() : jid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireEvent(int i, Object obj) {
        int size;
        AgentRosterListener[] agentRosterListenerArr;
        synchronized (this.listeners) {
            size = this.listeners.size();
            agentRosterListenerArr = new AgentRosterListener[size];
            this.listeners.toArray(agentRosterListenerArr);
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (i == 0) {
                agentRosterListenerArr[i2].agentAdded((EntityBareJid) obj);
            } else if (i == 1) {
                agentRosterListenerArr[i2].agentRemoved((EntityBareJid) obj);
            } else if (i == 2) {
                agentRosterListenerArr[i2].presenceChanged((Presence) obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Presence synthesizeUnvailablePresence(Jid jid) {
        return ((PresenceBuilder) StanzaBuilder.buildPresence().ofType(Presence.Type.unavailable).from(jid)).build();
    }

    private class PresencePacketListener implements StanzaListener {
        private PresencePacketListener() {
        }

        @Override // org.jivesoftware.smack.StanzaListener
        public void processStanza(Stanza stanza) {
            Map map;
            Presence presence = (Presence) stanza;
            EntityFullJid entityFullJidAsEntityFullJidIfPossible = presence.getFrom().asEntityFullJidIfPossible();
            if (entityFullJidAsEntityFullJidIfPossible == null) {
                AgentRoster.LOGGER.warning("Presence with non full JID from: " + ((Object) presence.toXML()));
                return;
            }
            Jid presenceMapKey = AgentRoster.this.getPresenceMapKey(entityFullJidAsEntityFullJidIfPossible);
            if (presence.getType() == Presence.Type.available) {
                AgentStatus agentStatus = (AgentStatus) presence.getExtensionElement(AgentStatus.ELEMENT_NAME, "http://jabber.org/protocol/workgroup");
                if (agentStatus != null && AgentRoster.this.workgroupJID.equals((CharSequence) agentStatus.getWorkgroupJID())) {
                    if (AgentRoster.this.presenceMap.get(presenceMapKey) != null) {
                        map = (Map) AgentRoster.this.presenceMap.get(presenceMapKey);
                    } else {
                        map = new HashMap();
                        AgentRoster.this.presenceMap.put(presenceMapKey, map);
                    }
                    synchronized (map) {
                        map.put(entityFullJidAsEntityFullJidIfPossible.getResourcepart(), presence);
                    }
                    synchronized (AgentRoster.this.entries) {
                        try {
                            Iterator it = AgentRoster.this.entries.iterator();
                            while (it.hasNext()) {
                                if (((EntityBareJid) it.next()).equals((CharSequence) presenceMapKey.asEntityBareJidIfPossible())) {
                                    AgentRoster.this.fireEvent(2, stanza);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            }
            if (presence.getType() == Presence.Type.unavailable) {
                if (AgentRoster.this.presenceMap.get(presenceMapKey) != null) {
                    Map map2 = (Map) AgentRoster.this.presenceMap.get(presenceMapKey);
                    synchronized (map2) {
                        map2.remove(entityFullJidAsEntityFullJidIfPossible.getResourcepart());
                    }
                    if (map2.isEmpty()) {
                        AgentRoster.this.presenceMap.remove(presenceMapKey);
                    }
                }
                synchronized (AgentRoster.this.entries) {
                    try {
                        Iterator it2 = AgentRoster.this.entries.iterator();
                        while (it2.hasNext()) {
                            if (((EntityBareJid) it2.next()).equals((CharSequence) presenceMapKey.asEntityBareJidIfPossible())) {
                                AgentRoster.this.fireEvent(2, stanza);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    private class AgentStatusListener implements StanzaListener {
        private AgentStatusListener() {
        }

        @Override // org.jivesoftware.smack.StanzaListener
        public void processStanza(Stanza stanza) {
            if (stanza instanceof AgentStatusRequest) {
                for (AgentStatusRequest.Item item : ((AgentStatusRequest) stanza).getAgents()) {
                    EntityBareJid jid = item.getJID();
                    if ("remove".equals(item.getType())) {
                        AgentRoster.this.presenceMap.remove(jid.asBareJid());
                        AgentRoster.this.fireEvent(1, jid);
                    } else {
                        AgentRoster.this.entries.add(jid);
                        AgentRoster.this.fireEvent(0, jid);
                    }
                }
                AgentRoster.this.rosterInitialized = true;
            }
        }
    }
}
