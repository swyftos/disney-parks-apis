package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface MessageEndpointListenerChangeListener extends ChangeListener<MessageEndpointListenerChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(MessageEndpointListenerChange messageEndpointListenerChange);
}
