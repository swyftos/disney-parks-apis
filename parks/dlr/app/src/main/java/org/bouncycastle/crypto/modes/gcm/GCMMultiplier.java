package org.bouncycastle.crypto.modes.gcm;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface GCMMultiplier {
    void init(byte[] bArr);

    void multiplyH(byte[] bArr);
}
