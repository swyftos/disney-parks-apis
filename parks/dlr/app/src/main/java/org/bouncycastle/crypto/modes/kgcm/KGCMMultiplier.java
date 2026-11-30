package org.bouncycastle.crypto.modes.kgcm;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface KGCMMultiplier {
    void init(long[] jArr);

    void multiplyH(long[] jArr);
}
