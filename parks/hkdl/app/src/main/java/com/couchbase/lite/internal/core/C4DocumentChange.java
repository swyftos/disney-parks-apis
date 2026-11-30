package com.couchbase.lite.internal.core;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4DocumentChange {
    private final String docID;
    private final boolean external;
    private final String revID;
    private final long sequence;

    private C4DocumentChange(String str, String str2, long j, boolean z) {
        this.docID = str;
        this.revID = str2;
        this.sequence = j;
        this.external = z;
    }

    public static C4DocumentChange createC4DocumentChange(String str, String str2, long j, boolean z) {
        if (str != null) {
            return new C4DocumentChange(str, str2, j, z);
        }
        Log.i(LogDomain.DATABASE, "Doc id is null in createC4DocumentChange");
        return null;
    }

    public String getDocID() {
        return this.docID;
    }

    public String getRevID() {
        return this.revID;
    }

    public long getSequence() {
        return this.sequence;
    }

    public boolean isExternal() {
        return this.external;
    }

    public String toString() {
        return "C4DocumentChange{" + this.docID + ", " + this.revID + ", " + this.sequence + ", " + this.external + "}";
    }
}
