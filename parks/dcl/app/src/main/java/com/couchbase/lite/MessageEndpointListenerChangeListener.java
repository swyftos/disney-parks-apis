package com.couchbase.lite;

/* JADX INFO: loaded from: classes3.dex */
@FunctionalInterface
public interface MessageEndpointListenerChangeListener extends ChangeListener<MessageEndpointListenerChange> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.couchbase.lite.ChangeListener
    void changed(MessageEndpointListenerChange messageEndpointListenerChange);
}
