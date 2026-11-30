package com.couchbase.lite;

import java.lang.Exception;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface UnitOfWork<E extends Exception> {
    void run() throws Exception;
}
