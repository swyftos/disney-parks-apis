package com.couchbase.lite.internal.core;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4DocumentChange {
    private final String docID;
    private final boolean external;
    private final String revID;
    private final long sequence;

    public static C4DocumentChange createC4DocumentChange(String str, String str2, long j, boolean z) {
        if (str != null) {
            return new C4DocumentChange(str, str2, j, z);
        }
        Log.i(LogDomain.DATABASE, "Doc id is null in createC4DocumentChange");
        return null;
    }

    private C4DocumentChange(String str, String str2, long j, boolean z) {
        this.docID = str;
        this.revID = str2;
        this.sequence = j;
        this.external = z;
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
