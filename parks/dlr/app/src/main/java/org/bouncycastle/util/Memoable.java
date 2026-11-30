package org.bouncycastle.util;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface Memoable {
    Memoable copy();

    void reset(Memoable memoable);
}
