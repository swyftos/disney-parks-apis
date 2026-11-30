package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface MessagingCompletion {
    void complete(boolean z, MessagingError messagingError);
}
