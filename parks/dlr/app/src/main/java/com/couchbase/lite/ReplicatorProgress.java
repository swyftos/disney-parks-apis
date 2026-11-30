package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
