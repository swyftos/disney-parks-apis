package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface MessageEndpointDelegate {
    MessageEndpointConnection createConnection(MessageEndpoint messageEndpoint);
}
