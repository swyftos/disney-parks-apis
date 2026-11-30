package com.couchbase.lite;

/* JADX INFO: loaded from: classes3.dex */
public interface ReplicatorConnection {
    void close(MessagingError messagingError);

    void receive(Message message);
}
