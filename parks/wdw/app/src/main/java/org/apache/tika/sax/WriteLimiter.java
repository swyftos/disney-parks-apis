package org.apache.tika.sax;

/* JADX INFO: loaded from: classes9.dex */
public interface WriteLimiter {
    int getWriteLimit();

    boolean isThrowOnWriteLimitReached();
}
