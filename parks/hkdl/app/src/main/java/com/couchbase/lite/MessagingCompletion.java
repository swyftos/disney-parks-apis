package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface MessagingCompletion {
    void complete(boolean z, MessagingError messagingError);
}
