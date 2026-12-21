package com.couchbase.lite;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
