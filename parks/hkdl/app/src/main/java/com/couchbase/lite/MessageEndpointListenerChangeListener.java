package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface MessageEndpointListenerChangeListener extends ChangeListener<MessageEndpointListenerChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(MessageEndpointListenerChange messageEndpointListenerChange);
}
