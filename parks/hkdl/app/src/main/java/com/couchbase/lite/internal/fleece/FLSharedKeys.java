package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class FLSharedKeys {
    private final long handle;

    public FLSharedKeys(long j) {
        this.handle = Preconditions.assertNotZero(j, "handle");
    }

    public long getHandle() {
        return this.handle;
    }
}
