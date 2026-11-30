package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface ReplicatorConnection {
    void close(MessagingError messagingError);

    void receive(Message message);
}
