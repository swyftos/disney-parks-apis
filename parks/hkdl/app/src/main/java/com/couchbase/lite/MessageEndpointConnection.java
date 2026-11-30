package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface MessageEndpointConnection {
    void close(Exception exc, MessagingCloseCompletion messagingCloseCompletion);

    void open(ReplicatorConnection replicatorConnection, MessagingCompletion messagingCompletion);

    void send(Message message, MessagingCompletion messagingCompletion);
}
