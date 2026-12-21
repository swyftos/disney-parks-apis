package org.jivesoftware.smackx.iot.discovery;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jivesoftware.smack.util.Async;
import org.jivesoftware.smackx.iot.element.NodeInfo;
import org.jxmpp.jid.BareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ThingState {
    private final List<ThingStateChangeListener> listeners = new CopyOnWriteArrayList();
    private final NodeInfo nodeInfo;
    private BareJid owner;
    private BareJid registry;
    private boolean removed;

    ThingState(NodeInfo nodeInfo) {
        this.nodeInfo = nodeInfo;
    }

    void setRegistry(BareJid bareJid) {
        this.registry = bareJid;
    }

    void setUnregistered() {
        this.registry = null;
    }

    void setOwner(final BareJid bareJid) {
        this.owner = bareJid;
        Async.go(new Runnable() { // from class: org.jivesoftware.smackx.iot.discovery.ThingState.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = ThingState.this.listeners.iterator();
                while (it.hasNext()) {
                    ((ThingStateChangeListener) it.next()).owned(bareJid);
                }
            }
        });
    }

    void setUnowned() {
        this.owner = null;
    }

    void setRemoved() {
        this.removed = true;
    }

    public NodeInfo getNodeInfo() {
        return this.nodeInfo;
    }

    public BareJid getRegistry() {
        return this.registry;
    }

    public BareJid getOwner() {
        return this.owner;
    }

    public boolean isOwned() {
        return this.owner != null;
    }

    public boolean isRemoved() {
        return this.removed;
    }

    public boolean setThingStateChangeListener(ThingStateChangeListener thingStateChangeListener) {
        return this.listeners.add(thingStateChangeListener);
    }

    public boolean removeThingStateChangeListener(ThingStateChangeListener thingStateChangeListener) {
        return this.listeners.remove(thingStateChangeListener);
    }
}
