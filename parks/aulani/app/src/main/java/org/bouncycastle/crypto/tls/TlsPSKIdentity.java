package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface TlsPSKIdentity {
    byte[] getPSK();

    byte[] getPSKIdentity();

    void notifyIdentityHint(byte[] bArr);

    void skipIdentityHint();
}
