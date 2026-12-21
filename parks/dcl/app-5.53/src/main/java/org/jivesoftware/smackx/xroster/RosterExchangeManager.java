package org.jivesoftware.smackx.xroster;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.MessageBuilder;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.roster.Roster;
import org.jivesoftware.smack.roster.RosterEntry;
import org.jivesoftware.smack.roster.RosterGroup;
import org.jivesoftware.smackx.xroster.packet.RosterExchange;
import org.jxmpp.jid.Jid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RosterExchangeManager {
    public static final String ELEMENT = "x";
    private static final Map<XMPPConnection, RosterExchangeManager> INSTANCES = new WeakHashMap();
    public static final String NAMESPACE = "jabber:x:roster";
    private static final StanzaFilter PACKET_FILTER = new StanzaExtensionFilter("x", NAMESPACE);
    private final StanzaListener packetListener;
    private final Set<RosterExchangeListener> rosterExchangeListeners = Collections.synchronizedSet(new HashSet());
    private final WeakReference<XMPPConnection> weakRefConnection;

    public static synchronized RosterExchangeManager getInstanceFor(XMPPConnection xMPPConnection) {
        RosterExchangeManager rosterExchangeManager;
        Map<XMPPConnection, RosterExchangeManager> map = INSTANCES;
        rosterExchangeManager = map.get(xMPPConnection);
        if (rosterExchangeManager == null) {
            rosterExchangeManager = new RosterExchangeManager(xMPPConnection);
            map.put(xMPPConnection, rosterExchangeManager);
        }
        return rosterExchangeManager;
    }

    public RosterExchangeManager(XMPPConnection xMPPConnection) {
        this.weakRefConnection = new WeakReference<>(xMPPConnection);
        StanzaListener stanzaListener = new StanzaListener() { // from class: org.jivesoftware.smackx.xroster.RosterExchangeManager.1
            @Override // org.jivesoftware.smack.StanzaListener
            public void processStanza(Stanza stanza) {
                Message message = (Message) stanza;
                RosterExchangeManager.this.fireRosterExchangeListeners(message.getFrom(), ((RosterExchange) message.getExtensionElement("x", RosterExchangeManager.NAMESPACE)).getRosterEntries());
            }
        };
        this.packetListener = stanzaListener;
        xMPPConnection.addAsyncStanzaListener(stanzaListener, PACKET_FILTER);
    }

    public void addRosterListener(RosterExchangeListener rosterExchangeListener) {
        this.rosterExchangeListeners.add(rosterExchangeListener);
    }

    public void removeRosterListener(RosterExchangeListener rosterExchangeListener) {
        this.rosterExchangeListeners.remove(rosterExchangeListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void send(Roster roster, Jid jid) throws SmackException.NotConnectedException, InterruptedException {
        XMPPConnection xMPPConnection = this.weakRefConnection.get();
        MessageBuilder messageBuilder = (MessageBuilder) xMPPConnection.getStanzaFactory().buildMessageStanza().to(jid);
        messageBuilder.addExtension(new RosterExchange(roster));
        xMPPConnection.sendStanza(messageBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void send(RosterEntry rosterEntry, Jid jid) throws SmackException.NotConnectedException, InterruptedException {
        XMPPConnection xMPPConnection = this.weakRefConnection.get();
        MessageBuilder messageBuilder = (MessageBuilder) xMPPConnection.getStanzaFactory().buildMessageStanza().to(jid);
        RosterExchange rosterExchange = new RosterExchange();
        rosterExchange.addRosterEntry(rosterEntry);
        messageBuilder.addExtension(rosterExchange);
        xMPPConnection.sendStanza(messageBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void send(RosterGroup rosterGroup, Jid jid) throws SmackException.NotConnectedException, InterruptedException {
        XMPPConnection xMPPConnection = this.weakRefConnection.get();
        MessageBuilder messageBuilder = (MessageBuilder) xMPPConnection.getStanzaFactory().buildMessageStanza().to(jid);
        RosterExchange rosterExchange = new RosterExchange();
        Iterator<RosterEntry> it = rosterGroup.getEntries().iterator();
        while (it.hasNext()) {
            rosterExchange.addRosterEntry(it.next());
        }
        messageBuilder.addExtension(rosterExchange);
        xMPPConnection.sendStanza(messageBuilder.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireRosterExchangeListeners(Jid jid, Iterator<RemoteRosterEntry> it) {
        int size;
        RosterExchangeListener[] rosterExchangeListenerArr;
        synchronized (this.rosterExchangeListeners) {
            size = this.rosterExchangeListeners.size();
            rosterExchangeListenerArr = new RosterExchangeListener[size];
            this.rosterExchangeListeners.toArray(rosterExchangeListenerArr);
        }
        for (int i = 0; i < size; i++) {
            rosterExchangeListenerArr[i].entriesReceived(jid, it);
        }
    }
}
