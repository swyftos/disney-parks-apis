package com.couchbase.lite;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface IndexUpdater extends ArrayInterface, Iterable<Object>, AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    void finish() throws CouchbaseLiteException;

    void setVector(List<Float> list, int i) throws CouchbaseLiteException;

    void skipVector(int i);
}
