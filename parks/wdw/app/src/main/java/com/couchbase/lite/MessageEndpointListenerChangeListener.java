package com.couchbase.lite;

/* JADX INFO: loaded from: classes32.dex */
@FunctionalInterface
public interface MessageEndpointListenerChangeListener extends ChangeListener<MessageEndpointListenerChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(MessageEndpointListenerChange messageEndpointListenerChange);
}
