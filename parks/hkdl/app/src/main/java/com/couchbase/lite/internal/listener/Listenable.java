package com.couchbase.lite.internal.listener;

import com.couchbase.lite.ChangeListener;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.ListenerToken;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface Listenable<T, L extends ChangeListener<T>> {
    ListenerToken addChangeListener(L l) throws CouchbaseLiteException;

    ListenerToken addChangeListener(Executor executor, L l) throws CouchbaseLiteException;
}
