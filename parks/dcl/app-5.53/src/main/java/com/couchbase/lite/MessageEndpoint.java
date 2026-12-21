package com.couchbase.lite;

import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    public String getUid() {
        return this.uid;
    }

    public Object getTarget() {
        return this.target;
    }

    public ProtocolType getProtocolType() {
        return this.protocolType;
    }

    public MessageEndpointDelegate getDelegate() {
        return this.delegate;
    }

    public String toString() {
        return "MessageEndpoint{" + this.uid + ", " + this.protocolType + ", " + this.target + "}";
    }

    public MessageFraming getMessageFraming() {
        return ProtocolType.getFramingForProtocol(this.protocolType);
    }
}
