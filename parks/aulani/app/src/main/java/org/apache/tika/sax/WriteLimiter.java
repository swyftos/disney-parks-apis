package org.apache.tika.sax;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface WriteLimiter {
    int getWriteLimit();

    boolean isThrowOnWriteLimitReached();
}
