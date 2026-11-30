package org.apache.tika.sax;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface WriteLimiter {
    int getWriteLimit();

    boolean isThrowOnWriteLimitReached();
}
