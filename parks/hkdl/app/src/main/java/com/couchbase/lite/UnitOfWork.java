package com.couchbase.lite;

import java.lang.Exception;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface UnitOfWork<E extends Exception> {
    void run() throws Exception;
}
