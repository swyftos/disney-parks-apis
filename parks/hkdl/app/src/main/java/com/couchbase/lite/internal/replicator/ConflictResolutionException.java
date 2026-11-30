package com.couchbase.lite.internal.replicator;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ConflictResolutionException extends Exception {
    public static final int FAILED_SELECTING_CONFLICTING_REVISION = -101;

    public ConflictResolutionException(String str) {
        super(str);
    }
}
