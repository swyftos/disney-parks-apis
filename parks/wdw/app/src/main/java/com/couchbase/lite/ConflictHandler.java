package com.couchbase.lite;

/* JADX INFO: loaded from: classes32.dex */
@FunctionalInterface
public interface ConflictHandler {
    boolean handle(MutableDocument mutableDocument, Document document);
}
