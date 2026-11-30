package org.apache.tika.sax;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface WriteLimiter {
    int getWriteLimit();

    boolean isThrowOnWriteLimitReached();
}
