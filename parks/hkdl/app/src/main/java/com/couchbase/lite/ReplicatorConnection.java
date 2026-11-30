package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface ReplicatorConnection {
    void close(MessagingError messagingError);

    void receive(Message message);
}
