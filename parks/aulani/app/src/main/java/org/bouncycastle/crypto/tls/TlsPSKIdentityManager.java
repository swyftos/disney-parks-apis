package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface TlsPSKIdentityManager {
    byte[] getHint();

    byte[] getPSK(byte[] bArr);
}
