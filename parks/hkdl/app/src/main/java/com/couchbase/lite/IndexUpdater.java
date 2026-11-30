package com.couchbase.lite;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface IndexUpdater extends ArrayInterface, Iterable<Object>, AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    void finish() throws CouchbaseLiteException;

    void setVector(List<Float> list, int i) throws CouchbaseLiteException;

    void skipVector(int i);
}
