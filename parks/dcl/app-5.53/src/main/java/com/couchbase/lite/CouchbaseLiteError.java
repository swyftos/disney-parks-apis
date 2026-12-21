package com.couchbase.lite;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CouchbaseLiteError extends IllegalStateException {
    public CouchbaseLiteError(String str) {
        this(str, null);
    }

    public CouchbaseLiteError(String str, Exception exc) {
        super(CouchbaseLiteException.getErrorMessage(str, exc), exc);
    }
}
