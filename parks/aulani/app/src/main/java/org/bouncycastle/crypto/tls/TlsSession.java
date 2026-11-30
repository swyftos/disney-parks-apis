package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface TlsSession {
    SessionParameters exportSessionParameters();

    byte[] getSessionID();

    void invalidate();

    boolean isResumable();
}
