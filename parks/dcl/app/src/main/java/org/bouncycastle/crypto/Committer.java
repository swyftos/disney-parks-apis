package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface Committer {
    Commitment commit(byte[] bArr);

    boolean isRevealed(Commitment commitment, byte[] bArr);
}
