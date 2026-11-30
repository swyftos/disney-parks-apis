package com.couchbase.lite;

import java.lang.Exception;

/* JADX INFO: loaded from: classes32.dex */
@FunctionalInterface
public interface UnitOfWork<E extends Exception> {
    void run() throws Exception;
}
