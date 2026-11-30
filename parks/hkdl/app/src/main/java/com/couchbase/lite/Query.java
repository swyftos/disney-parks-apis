package com.couchbase.lite;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface Query {
    ListenerToken addChangeListener(QueryChangeListener queryChangeListener);

    ListenerToken addChangeListener(Executor executor, QueryChangeListener queryChangeListener);

    ResultSet execute() throws CouchbaseLiteException;

    String explain() throws CouchbaseLiteException;

    Parameters getParameters();

    @Deprecated
    void removeChangeListener(ListenerToken listenerToken);

    void setParameters(Parameters parameters) throws CouchbaseLiteException;
}
