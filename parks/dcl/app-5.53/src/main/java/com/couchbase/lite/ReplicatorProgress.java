package com.couchbase.lite;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ReplicatorProgress {
    private final long completed;
    private final long total;

    ReplicatorProgress(long j, long j2) {
        this.completed = j;
        this.total = j2;
    }

    public long getCompleted() {
        return this.completed;
    }

    public long getTotal() {
        return this.total;
    }

    public String toString() {
        return "Progress{completed=" + this.completed + ", total=" + this.total + '}';
    }
}
