package com.couchbase.lite;

/* JADX INFO: loaded from: classes32.dex */
@FunctionalInterface
public interface MessagingCompletion {
    void complete(boolean z, MessagingError messagingError);
}
