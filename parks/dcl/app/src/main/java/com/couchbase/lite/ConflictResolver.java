package com.couchbase.lite;

/* JADX INFO: loaded from: classes3.dex */
@FunctionalInterface
public interface ConflictResolver {
    public static final ConflictResolver DEFAULT = new DefaultConflictResolver();

    Document resolve(Conflict conflict);
}
