package org.jivesoftware.smackx.pubsub;

import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smackx.disco.packet.DiscoverInfo;
import org.jxmpp.jid.BareJid;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class PubSubException extends SmackException {
    private static final long serialVersionUID = 1;
    private final String nodeId;

    protected PubSubException(String str) {
        this.nodeId = str;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public static class NotALeafNodeException extends PubSubException {
        private static final long serialVersionUID = 1;
        private final BareJid pubSubService;

        NotALeafNodeException(String str, BareJid bareJid) {
            super(str);
            this.pubSubService = bareJid;
        }

        public BareJid getPubSubService() {
            return this.pubSubService;
        }
    }

    public static class NotAPubSubNodeException extends PubSubException {
        private static final long serialVersionUID = 1;
        private final DiscoverInfo discoverInfo;

        NotAPubSubNodeException(String str, DiscoverInfo discoverInfo) {
            super(str);
            this.discoverInfo = discoverInfo;
        }

        public DiscoverInfo getDiscoverInfo() {
            return this.discoverInfo;
        }
    }
}
