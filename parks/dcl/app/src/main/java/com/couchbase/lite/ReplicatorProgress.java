package com.couchbase.lite;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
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
        return "Progress{completed=" + this.completed + ", total=" + this.total + AbstractJsonLexerKt.END_OBJ;
    }
}
