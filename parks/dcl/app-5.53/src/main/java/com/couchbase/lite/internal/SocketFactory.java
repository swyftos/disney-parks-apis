package com.couchbase.lite.internal;

import com.couchbase.lite.Endpoint;
import com.couchbase.lite.MessageEndpoint;
import com.couchbase.lite.ReplicatorConfiguration;
import com.couchbase.lite.internal.replicator.CBLCookieStore;
import com.couchbase.lite.internal.replicator.MessageSocket;
import com.couchbase.lite.internal.sockets.SocketFromCore;
import com.couchbase.lite.internal.sockets.SocketToCore;
import com.couchbase.lite.internal.utils.Fn;
import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SocketFactory extends AbstractSocketFactory {
    public SocketFactory(ReplicatorConfiguration replicatorConfiguration, CBLCookieStore cBLCookieStore, Fn.Consumer<List<Certificate>> consumer) {
        super(replicatorConfiguration, cBLCookieStore, consumer);
    }

    @Override // com.couchbase.lite.internal.AbstractSocketFactory
    protected SocketFromCore createPlatformSocket(SocketToCore socketToCore) {
        Endpoint endpoint = this.endpoint;
        if (!(endpoint instanceof MessageEndpoint)) {
            return null;
        }
        MessageEndpoint messageEndpoint = (MessageEndpoint) endpoint;
        return MessageSocket.create(socketToCore, messageEndpoint.getDelegate().createConnection(messageEndpoint), messageEndpoint.getMessageFraming());
    }
}
