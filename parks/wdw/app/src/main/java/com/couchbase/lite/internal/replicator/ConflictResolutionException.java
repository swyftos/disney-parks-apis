package com.couchbase.lite.internal.replicator;

/* JADX INFO: loaded from: classes32.dex */
public class ConflictResolutionException extends Exception {
    public static final int FAILED_SELECTING_CONFLICTING_REVISION = -101;

    public ConflictResolutionException(String str) {
        super(str);
    }
}
