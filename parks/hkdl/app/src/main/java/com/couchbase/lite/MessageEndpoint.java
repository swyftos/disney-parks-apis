package com.couchbase.lite;

import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class MessageEndpoint implements Endpoint {
    private final MessageEndpointDelegate delegate;
    private final ProtocolType protocolType;
    private final Object target;
    private final String uid;

    public MessageEndpoint(String str, Object obj, ProtocolType protocolType, MessageEndpointDelegate messageEndpointDelegate) {
        Preconditions.assertNotNull(str, "uid");
        Preconditions.assertNotNull(protocolType, "protocolType");
        Preconditions.assertNotNull(messageEndpointDelegate, "delegate");
        this.uid = str;
        this.target = obj;
        this.protocolType = protocolType;
        this.delegate = messageEndpointDelegate;
    }

    public MessageEndpointDelegate getDelegate() {
        return this.delegate;
    }

    public MessageFraming getMessageFraming() {
        return ProtocolType.getFramingForProtocol(this.protocolType);
    }

    public ProtocolType getProtocolType() {
        return this.protocolType;
    }

    public Object getTarget() {
        return this.target;
    }

    public String getUid() {
        return this.uid;
    }

    public String toString() {
        return "MessageEndpoint{" + this.uid + ", " + this.protocolType + ", " + this.target + "}";
    }
}
