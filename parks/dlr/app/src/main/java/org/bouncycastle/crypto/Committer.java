package org.bouncycastle.crypto;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface Committer {
    Commitment commit(byte[] bArr);

    boolean isRevealed(Commitment commitment, byte[] bArr);
}
