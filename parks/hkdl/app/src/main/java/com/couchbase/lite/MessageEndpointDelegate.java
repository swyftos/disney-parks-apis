package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface MessageEndpointDelegate {
    MessageEndpointConnection createConnection(MessageEndpoint messageEndpoint);
}
