package com.couchbase.lite;

/* JADX INFO: loaded from: classes3.dex */
@FunctionalInterface
public interface MessageEndpointDelegate {
    MessageEndpointConnection createConnection(MessageEndpoint messageEndpoint);
}
